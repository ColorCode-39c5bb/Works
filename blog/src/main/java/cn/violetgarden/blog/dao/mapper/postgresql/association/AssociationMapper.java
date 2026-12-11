package cn.violetgarden.blog.dao.mapper.postgresql.association;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.builder.annotation.ProviderContext;

import cn.violetgarden.blog.entity.postgresql.annotation.AssociationKey;
import cn.violetgarden.blog.entity.postgresql.annotation.PrimaryKey;

public interface AssociationMapper<E0, E1, E2> {
@SelectProvider(type=SQLProvider.class, method="select_association_by")
public E2[] select_association_by(Object[] array_e);
@SelectProvider(type=SQLProvider.class, method="select_entity_by0")
public E1[] select_entity_by0(E0[] array_e0);
@SelectProvider(type=SQLProvider.class, method="select_entity_by1")
public E0[] select_entity_by1(E1[] array_e1);

static Map<Class<?>, Type[]> cache_generic = new HashMap<>();
default <E,R> Map<E, List<R>> select_entity_by(E[] array_e){
	E2[] e2s = select_association_by(array_e);
	Type[] array_class = AssociationMapper.cache_generic.get(Stream.of(this.getClass().getInterfaces()).filter(i->AssociationMapper.cache_generic.get(i)!=null).findFirst().get());
	Map<Class<?>, Field> map_clz__e2_field__association = AssociationMapper.cache_clz_field.get(array_class[2]);

	R[] array_r = null;
	if(array_e.getClass().getComponentType()==array_class[0]){
		array_r = (R[])select_entity_by0((E0[])array_e);
	}else{
		array_r = (R[])select_entity_by1((E1[])array_e);
	}
	Field ef = map_clz__e2_field__association.get(array_e.getClass().getComponentType());
	Field rf = map_clz__e2_field__association.get(array_r.getClass().getComponentType());

	Map<Object, E> pkve = Arrays.stream(array_e).collect(Collectors.toMap(AssociationMapper::getPrimaryKeyValue, i->i));
	Map<Object, R> pkvr = Arrays.stream(array_r).collect(Collectors.toMap(AssociationMapper::getPrimaryKeyValue, i->i));
	Map<E, List<R>> retult = Arrays.stream(array_e).collect(Collectors.toMap(k->k, v->new ArrayList<>()));
	for(E2 e2 : e2s)
		try {
			retult.get(pkve.get(ef.get(e2))).add(pkvr.get(rf.get(e2)));
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		}
	retult.put(null, Arrays.asList(array_r));
	return retult;
}

static Map<Class<?>, Map<Class<?>, Field>> cache_clz_field = new HashMap<>();
private static Object getPrimaryKeyValue(Object entity){
	try {
		if(AssociationMapper.cache_clz_field.containsKey(entity.getClass())) return AssociationMapper.cache_clz_field.get(entity.getClass()).get(null).get(entity);
		Field field_primary = entity.getClass().getDeclaredField(entity.getClass().getAnnotation(PrimaryKey.class).value());
		Map<Class<?>, Field> map_default = new HashMap<>(1);
		map_default.put(null, field_primary);
		AssociationMapper.cache_clz_field.put(entity.getClass(), map_default);
		return field_primary.get(entity);
	} catch (NoSuchFieldException | IllegalAccessException e) {
		e.printStackTrace();
		return null;
	}
}


public static class SQLProvider{
public static String select_association_by(ProviderContext context, Object[] array_e){
	Class<?> class_mapper = context.getMapperType();
	Class<?>[] array_class = null;
	if((array_class=(Class<?>[])AssociationMapper.cache_generic.get(class_mapper))==null){
		array_class = Arrays.stream(
			((ParameterizedType)Arrays.stream(class_mapper.getGenericInterfaces())
			.filter(type->type instanceof ParameterizedType && ((ParameterizedType)type).getRawType()==AssociationMapper.class)
			.findFirst().get()).getActualTypeArguments()
		).toArray(Class<?>[]::new);
		AssociationMapper.cache_generic.put(class_mapper, array_class);
	}

	Map<Class<?>, Field> map_clz__e2_field__association = null;
	if((map_clz__e2_field__association=AssociationMapper.cache_clz_field.get(array_class[2]))==null){
		map_clz__e2_field__association = new HashMap<>(2);
		for(Field field:array_class[2].getDeclaredFields()){
			AssociationKey ak = field.getAnnotation(AssociationKey.class);
			if(ak==null) continue;
			map_clz__e2_field__association.put(ak.value(), field);
		}
		AssociationMapper.cache_clz_field.put(array_class[2], map_clz__e2_field__association);
	}

	String[] format = null;
	if(array_e.getClass().getComponentType() == array_class[0]){ format = new String[]{
		"association.\""+array_class[2].getSimpleName()+"\"",
		map_clz__e2_field__association.get(array_class[0]).getName(),
		array_class[0].getAnnotation(PrimaryKey.class).value()
	};}else if(array_e.getClass().getComponentType() == array_class[1]){ format = new String[]{
		"association.\""+array_class[2].getSimpleName()+"\"",
		map_clz__e2_field__association.get(array_class[1]).getName(),
		array_class[1].getAnnotation(PrimaryKey.class).value()
	};}else{
		//throw new Exception();
	}
	return String.format("<script>%s</script>", String.format("""
		SELECT * FROM %s WHERE %s IN <foreach collection="array_e" item="i" open="(" close=")" separator=",">#{i.%s}</foreach>
	""", format));
}
public static String select_entity_by0(ProviderContext context, Object[] array_e0){
	Class<?>[] array_class = (Class<?>[])AssociationMapper.cache_generic.get(context.getMapperType());
	Map<Class<?>, Field> map_clz__e2_field__association = AssociationMapper.cache_clz_field.get(array_class[2]);
	return String.format("<script>%s</script>", String.format("""
		SELECT * FROM %s WHERE %s IN (SELECT %s FROM %s WHERE %s IN <foreach collection="array_e0" item="i" open="(" close=")" separator=",">#{i.%s}</foreach>)
	""", new String[]{
		"public.\""+array_class[1].getSimpleName()+"\"",
		array_class[1].getAnnotation(PrimaryKey.class).value(),
		map_clz__e2_field__association.get(array_class[1]).getName(),
		"association.\""+array_class[2].getSimpleName()+"\"",
		map_clz__e2_field__association.get(array_class[0]).getName(),
		array_class[0].getAnnotation(PrimaryKey.class).value()
	}));
}
public static String select_entity_by1(ProviderContext context, Object[] array_e1){
	Class<?>[] array_class = (Class<?>[])AssociationMapper.cache_generic.get(context.getMapperType());
	Map<Class<?>, Field> map_clz__e2_field__association = AssociationMapper.cache_clz_field.get(array_class[2]);
	return String.format("<script>%s</script>", String.format("""
		SELECT * FROM %s WHERE %s IN (SELECT %s FROM %s WHERE %s IN <foreach collection="array_e1" item="i" open="(" close=")" separator=",">#{i.%s}</foreach>)
	""", new String[]{
		"public.\""+array_class[0].getSimpleName()+"\"",
		array_class[0].getAnnotation(PrimaryKey.class).value(),
		map_clz__e2_field__association.get(array_class[0]).getName(),
		"association.\""+array_class[2].getSimpleName()+"\"",
		map_clz__e2_field__association.get(array_class[1]).getName(),
		array_class[1].getAnnotation(PrimaryKey.class).value()
	}));
}
}


}
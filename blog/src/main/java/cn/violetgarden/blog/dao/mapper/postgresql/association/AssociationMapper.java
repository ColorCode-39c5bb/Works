package cn.violetgarden.blog.dao.mapper.postgresql.association;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.builder.annotation.ProviderContext;
import org.apache.ibatis.reflection.factory.DefaultObjectFactory;
import org.apache.ibatis.reflection.factory.ObjectFactory;

import cn.violetgarden.blog.entity.postgresql.annotation.AssociationKey;
import cn.violetgarden.blog.entity.postgresql.annotation.PrimaryKey;

public interface AssociationMapper<E0, E1, E2> {
@SelectProvider(type=SQLProvider.class, method="select_association_by")
public <T> E2[] select_association_by(T[] t);
@SelectProvider(type=SQLProvider.class, method="select_entity_by")
public List<Map<String, Object>> select_entity_by(Object[] t);

static ObjectFactory factory = new DefaultObjectFactory();
static Map<Class<?>, Type[]> cache_generic = new HashMap<>();
default <R, T> Map<T, List<R>> select_entity_by_mapped(T[] t) throws IllegalAccessException{
	E2[] e2s = select_association_by(t);
	Class<?>[] cs = (Class<?>[])cache_generic.get(Stream.of(this.getClass().getInterfaces()).filter(i->cache_generic.get(i)!=null).findFirst().get());

	Object[] r = null; short tfi = -1, rfi = -1;
	if(t.getClass().getComponentType()==cs[0]){
		r = select_entity_by(t).stream()
		.map(map->factory.create(
			cs[1],
			Stream.of(cs[1].getDeclaredFields()).filter(filed->filed.getAnnotation(AssociationKey.class)==null).<Class<?>>map(filed->filed.getType()).toList(),
			List.copyOf(map.values())
		)).toArray();
		tfi = 0; rfi = 1;
	}else{
		r = select_entity_by(t).stream()
		.map(map->factory.create(
			cs[0],
			Stream.of(cs[0].getDeclaredFields()).filter(filed->filed.getAnnotation(AssociationKey.class)==null).<Class<?>>map(filed->filed.getType()).toList(),
			List.copyOf(map.values())
		)).toArray();
		tfi = 1; rfi = 0;
	}
	Map<Object, T> pkvt = Stream.of(t).collect(Collectors.toMap(AssociationMapper::getPrimaryKeyValue, i->i));
	Map<Object, R> pkvr = Stream.of((R[])r).collect(Collectors.toMap(AssociationMapper::getPrimaryKeyValue, i->i));
	Map<T, List<R>> retult = Stream.of(t).collect(Collectors.toMap(k->k, v->new ArrayList<R>()));
	for(E2 e2 : e2s) retult.get(pkvt.get(e2.getClass().getDeclaredFields()[tfi].get(e2))).add(pkvr.get(e2.getClass().getDeclaredFields()[rfi].get(e2)));
	return retult;
}

static Map<Class<?>, Field> cache = new HashMap<>();
private static Object getPrimaryKeyValue(Object entity){
	try {
		if(cache.containsKey(entity.getClass())) return cache.get(entity.getClass()).get(entity);
		Field pk = entity.getClass().getDeclaredField(entity.getClass().getAnnotation(PrimaryKey.class).value());
		cache.put(entity.getClass(), pk);
		return pk.get(entity);
	} catch (NoSuchFieldException | IllegalAccessException e) {
		e.printStackTrace();
		return null;
	}
}

public static class SQLProvider{
public static String select_association_by(ProviderContext context, Object[] t){
	Class<?>[] cs = Stream.of(((ParameterizedType)Stream.of(context.getMapperType().getGenericInterfaces()).filter(type->type instanceof ParameterizedType&&((ParameterizedType)type).getRawType()==AssociationMapper.class).findFirst().get()).getActualTypeArguments()).map(a->(Class<?>)a).toArray(Class<?>[]::new);
	AssociationMapper.cache_generic.put(context.getMapperType(), cs);
	String[] format = null;
	if(t.getClass().getComponentType() == cs[0]){ format = new String[]{
		"association.\""+cs[2].getSimpleName()+"\"",
		cs[2].getDeclaredFields()[0].getName(),
		cs[0].getAnnotation(PrimaryKey.class).value()
	};}else if(t.getClass().getComponentType() == cs[1]){ format = new String[]{
		"association.\""+cs[2].getSimpleName()+"\"",
		cs[2].getDeclaredFields()[1].getName(),
		cs[1].getAnnotation(PrimaryKey.class).value()
	};}else{
		//throw new Exception();
	}
	return String.format("<script>%s</script>", String.format("""
		SELECT * FROM %s WHERE %s IN <foreach collection="t" item="i" open="(" close=")" separator=",">#{i.%s}</foreach>
	""", format));
}
public static String select_entity_by(ProviderContext context, Object[] t){
	Class<?>[] cs = Stream.of(((ParameterizedType)Stream.of(context.getMapperType().getGenericInterfaces()).filter(type->type instanceof ParameterizedType&&((ParameterizedType)type).getRawType()==AssociationMapper.class).findFirst().get()).getActualTypeArguments()).map(a->(Class<?>)a).toArray(Class<?>[]::new);
	AssociationMapper.cache_generic.put(context.getMapperType(), cs);
	String[] format = null;
	if(t.getClass().getComponentType() == cs[0]){ format = new String[]{
		"public.\""+cs[1].getSimpleName()+"\"",
		cs[1].getAnnotation(PrimaryKey.class).value(),
		cs[2].getDeclaredFields()[1].getName(),
		"association.\""+cs[2].getSimpleName()+"\"",
		cs[2].getDeclaredFields()[0].getName(),
		cs[0].getAnnotation(PrimaryKey.class).value()
	};}else{ format = new String[]{
		"public.\""+cs[0].getSimpleName()+"\"",
		cs[0].getAnnotation(PrimaryKey.class).value(),
		cs[2].getDeclaredFields()[0].getName(),
		"association.\""+cs[2].getSimpleName()+"\"",
		cs[2].getDeclaredFields()[1].getName(),
		cs[1].getAnnotation(PrimaryKey.class).value()
	};}
	return String.format("<script>%s</script>", String.format("""
		SELECT * FROM %s WHERE %s IN (SELECT %s FROM %s WHERE %s IN <foreach collection="t" item="i" open="(" close=")" separator=",">#{i.%s}</foreach>)
	""", format));
}

}


}
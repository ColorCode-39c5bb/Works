import {getTemplate} from "@/reactiveframework.js";
import apipath from "@/apipath.js";
getTemplate(import.meta.url, "blog.html").then((templateDocument)=>{
	BlogHome.template = templateDocument.getElementById("blog-home");
});
export default function BlogHome(){
	const _this = Reflect.construct(HTMLElement, [], BlogHome);
	_this.initShadowRoot(BlogHome);
	_this.elements_todo={
		item_article: _this.querySelector("[slot='item-article']"),
		pagination: _this.querySelector("[slot='pagination']"),
		page_article: window.router.Ns_link_page.get("./article"),
	};
	_this.addEventListener("click", function(e){
		if(e.target.tagName != "ARTICLE-CARD") return;
		window.router.push("./article?id="+e.target.reactivedata.datavalue.id);
		_this.elements_todo.page_article.reactiverender(e.target.reactivedata.datavalue);
	});
	_this.elements_todo.pagination.addEventListener("pagechange", function(e){
		let page = _this.reactivedata.datavalue.requestbody.page;
		switch(e.detail){
			case "prev": page-=1; break;
			case "next": page+=1; break;
		}
		const pagetotal_torender = page*_this.reactivedata.datavalue.requestbody.pagesize;
		if(0==pagetotal_torender||pagetotal_torender>_this.reactivedata.datavalue.articles.length) return;
		_this.reactiverender({requestbody: {page}});
	});
	_this.reactiverender({ pagination: {pagercount: 7} });
	return _this;
}
Object.setPrototypeOf(BlogHome.prototype, HTMLElement.prototype); Object.setPrototypeOf(BlogHome, HTMLElement);
Object.defineProperty(BlogHome, "observedAttributes", {get: function() {return []}});
BlogHome.prototype.connectedCallback = function(){
}
BlogHome.prototype.attributeChangedCallback = function(name, oldValue, newValue){
}
BlogHome.prototype.disconnectedCallback = function(){
}
BlogHome.prototype.adoptedCallback = function(){
}
BlogHome.prototype.reactiverender = async function(delta, value){
	const {item_article:el_item_article, pagination:el_pagination, }=this.elements_todo;
	if(delta.pagination){
		el_pagination.reactiverender(delta.pagination);
	}
	if(delta.requestbody){ //keys.length > 0
		for(let key in delta.requestbody) if(key!="page") return this.reactiverender({requestbody: {page: 1}});
		if(Object.keys(value.requestbody).length==5){
			this.reactiverender({
				articles: fetch(apipath.path_api_articles, {
					method: "PUT", headers: {"Content-Type": "application/json",},
					body: JSON.stringify(value.requestbody)
				}).then((response)=>response.json()),
				pagination: {totalpage: 1, page: value.requestbody.page}
			});
		}
	}
	if(delta.articles){
		this.classList.add("loading");
		el_item_article.reactiverender_for(await delta.articles);
		this.classList.remove("loading");
	}
}

BlogHome.prototype.RDCLASS = function(){
	this.construction = {
		isprimary: false,
		data_default: {
			requestbody: undefined,
			articles: null,
			pagination: null,
		},
		requestbody: {isprimary: false},
		articles: {data_default: []},
		pagination: {mergemode: "mode_transitive", data_default: null},
	}
	return this;
}
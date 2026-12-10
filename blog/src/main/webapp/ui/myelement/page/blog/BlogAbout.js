import {getTemplate} from "@/reactiveframework.js";
getTemplate(import.meta.url, "blog.html").then((templateDocument)=>{
	BlogAbout.template = templateDocument.getElementById("blog-about");
});
export default function BlogAbout(){
	const _this = Reflect.construct(HTMLElement, [], BlogAbout);
	_this.initShadowRoot(BlogAbout);
	_this.elements_todo={
		item_about: _this.querySelector("[slot='item-about']"),
	};
	return _this;
}
Object.setPrototypeOf(BlogAbout.prototype, HTMLElement.prototype); Object.setPrototypeOf(BlogAbout, HTMLElement);
Object.defineProperty(BlogAbout, "observedAttributes", {get: function() {return []}});
BlogAbout.prototype.connectedCallback = function(){
}
BlogAbout.prototype.attributeChangedCallback = function(name, oldValue, newValue){
}
BlogAbout.prototype.disconnectedCallback = function(){
}
BlogAbout.prototype.adoptedCallback = function(){
}
BlogAbout.prototype.reactiverender = function(delta, value){
	const {item_about}=this.elements_todo;
	item_about.reactiverender_for(value);
}

//BlogAbout.prototype.RDCLASS = function(){
//	this.construction = {
//		mergemode: "mode_incremental", isprimary: false,
//
//	};
//	return this;
//}
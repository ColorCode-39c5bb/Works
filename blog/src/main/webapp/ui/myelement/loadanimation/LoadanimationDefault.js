import {getTemplate} from "@/reactiveframework.js";
templatePromise.then((templateDocument)=>{
	LoadAnimationDefault.template = templateDocument.getElementById("loadanimation-default");
});
export default function LoadAnimationDefault(){
	const _this = Reflect.construct(HTMLElement, [], LoadAnimationDefault);
	_this.initShadowRoot(LoadAnimationDefault);
	_this.elements_todo={};
	return _this;
}
Object.setPrototypeOf(LoadAnimationDefault.prototype, HTMLElement.prototype); Object.setPrototypeOf(LoadAnimationDefault, HTMLElement);
Object.defineProperty(LoadAnimationDefault, "observedAttributes", {get: function() {return []}});
LoadAnimationDefault.prototype.connectedCallback = function(){}
LoadAnimationDefault.prototype.attributeChangedCallback = function(name, oldValue, newValue){}
LoadAnimationDefault.prototype.disconnectedCallback = function(){}
LoadAnimationDefault.prototype.adoptedCallback = function(){}
//LoadAnimationDefault.prototype.reactiverender = function(delta){
//	const {}=this.elements_todo;
//
//}

//LoadAnimationDefault.prototype.RDCLASS = function(){
//	this.construction = {
//		mergemode: "mode_incremental", isprimary: false,
//
//	};
//	return this;
//}
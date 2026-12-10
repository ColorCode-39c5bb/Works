import {getTemplate} from "@/reactiveframework.js";
import apipath from "@/apipath.js";
getTemplate(import.meta.url, "page.html").then((templateDocument)=>{
	BlogNavigation.template = templateDocument.getElementById("blog-navigation");
});
export default function BlogNavigation(){
	const _this = Reflect.construct(HTMLElement, [], BlogNavigation);
	_this.initShadowRoot(BlogNavigation);
	_this.elements_todo={
		avatar: _this.shadowRoot.getElementById("avatar"),
		nick: _this.shadowRoot.getElementById("nick"),
		signature: _this.shadowRoot.getElementById("signature"),
	};
	return _this;
}
Object.setPrototypeOf(BlogNavigation.prototype, HTMLElement.prototype);
Object.setPrototypeOf(BlogNavigation, HTMLElement);
Object.defineProperty(BlogNavigation, "observedAttributes", {get: function() {return ["value"]}});
BlogNavigation.prototype.connectedCallback = function(){
}
BlogNavigation.prototype.attributeChangedCallback = function(name, oldValue, newValue){

}
BlogNavigation.prototype.disconnectedCallback = function(){

}
BlogNavigation.prototype.adoptedCallback = function(){

}
BlogNavigation.prototype.reactiverender = function(delta, value){
	const {avatar: el_avatar, nick: el_nick, signature: el_signature} = this.elements_todo;
	const rd_profile = JSON.parse(value.profile.value);
	el_avatar.src = apipath.path_resource_avatar+rd_profile.avatar;
	el_nick.innerText = value.nick;
	el_signature.reactiverender(rd_profile.signatures || []);
}

import {getTemplate} from "@/reactiveframework.js";
getTemplate(import.meta.url, "template.html").then((templateDocument)=>{
	AboutCard.template = templateDocument.getElementById("about-card");
});
export default function AboutCard(){
	const _this = Reflect.construct(HTMLElement, [], AboutCard);
	_this.initShadowRoot(AboutCard);
	_this.elements_todo={
		title: _this.shadowRoot.getElementById("title"),
		content: _this.shadowRoot.getElementById("content"),
	};
	return _this;
}
Object.setPrototypeOf(AboutCard.prototype, HTMLElement.prototype); Object.setPrototypeOf(AboutCard, HTMLElement);
Object.defineProperty(AboutCard, "observedAttributes", {get: function() {return []}});
AboutCard.prototype.connectedCallback = function(){
}
AboutCard.prototype.attributeChangedCallback = function(name, oldValue, newValue){
}
AboutCard.prototype.disconnectedCallback = function(){
}
AboutCard.prototype.adoptedCallback = function(){
}
AboutCard.prototype.reactiverender = function(delta, value){
	const {title: el_title, content: el_content} = this.elements_todo;
	el_title.innerHTML = value.title;
	el_content.innerHTML = value.content[0].text;
}

AboutCard.prototype.RDCLASS = function(){
	this.construction = {
		data_default: {
			title: "标题",
			content: [{text: "内容"}]
		}
	};
	return this;
}
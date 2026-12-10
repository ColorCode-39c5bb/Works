import {getTemplate} from "@/reactiveframework.js";
import apipath from "@/apipath.js";
getTemplate(import.meta.url, "template.html").then((templateDocument)=>{
	ArticleCard.template = templateDocument.getElementById("article-card");
});
export default function ArticleCard(){
	const _this = Reflect.construct(HTMLElement, [], ArticleCard);
	_this.initShadowRoot(ArticleCard);
	_this.elements_todo={
		cover: _this.shadowRoot.getElementById("cover"),
		title: _this.shadowRoot.getElementById("title"),
		preview: _this.shadowRoot.getElementById("preview"),
		tag: _this.shadowRoot.querySelector(".tag"),
	};
	return _this;
}
Object.setPrototypeOf(ArticleCard.prototype, HTMLElement.prototype); Object.setPrototypeOf(ArticleCard, HTMLElement);
Object.defineProperty(ArticleCard, "observedAttributes", {get: function() {return []}});
ArticleCard.prototype.connectedCallback = function(){
}
ArticleCard.prototype.attributeChangedCallback = function(name, oldValue, newValue){
}
ArticleCard.prototype.disconnectedCallback = function(){
}
ArticleCard.prototype.adoptedCallback = function(){
}
ArticleCard.prototype.reactiverender = function(delta, value){
	const {cover, title, preview, tag} = this.elements_todo;
	cover.src = apipath.path_resource_cover+value.cover;
	title.textContent = value.title;
	preview.textContent = value.content.slice(0, 100);
	tag.reactiverender_for(value.tags, function(tag){
		this.innerText = tag.name;
	})
}

ArticleCard.prototype.RDCLASS = function(){
	this.construction = {
		data_default: {
			cover: "封面URL",
			title: "标题",
			content: "内容",
			tags: [{name: "无标签"}]
		}
	};
	return this;
}
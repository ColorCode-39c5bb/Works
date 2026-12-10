import {getTemplate} from "@/reactiveframework.js";
getTemplate(import.meta.url, "page.html").then((templateDocument)=>{
	PageArticle.template = templateDocument.getElementById("page-article");
});
export default function PageArticle(){
	const _this = Reflect.construct(HTMLElement, [], PageArticle);
	_this.initShadowRoot(PageArticle);
	_this.elements_todo = {
		title: _this.shadowRoot.getElementById("title"),
		create_date: _this.shadowRoot.getElementById("create-date"),
		update_date: _this.shadowRoot.getElementById("update-date"),
		read: _this.shadowRoot.getElementById("read"),
		cover: _this.shadowRoot.getElementById("cover"),
		content: _this.shadowRoot.getElementById("content"),
		tag: _this.shadowRoot.querySelector(".tag"),
		account_nick: _this.shadowRoot.getElementById("account-nick"),

		pageblog: window.router.Ns_link_page.get("./blog"),
	};

	_this.elements_todo.account_nick.addEventListener("click", function(e){
		_this.elements_todo.pageblog.reactiverender({blogs: [{account: _this.reactivedata.datavalue.accounts[0]}], account_cur: _this.reactivedata.datavalue.accounts[0]});
		window.router.push("./blog");
	});
	return _this;
}
Object.setPrototypeOf(PageArticle.prototype, HTMLElement.prototype);
Object.setPrototypeOf(PageArticle, HTMLElement);
Object.defineProperty(PageArticle, "observedAttributes", {get: function() {return ["value"]}});
PageArticle.prototype.connectedCallback = function(){
	this.reactiverender(this.RDCLASS.flag_connectedcallback);
}
PageArticle.prototype.attributeChangedCallback = function(name, oldValue, newValue){

}
PageArticle.prototype.disconnectedCallback = function(){

}
PageArticle.prototype.adoptedCallback = function(){

}
PageArticle.prototype.reactiverender = function(delta, value){
	const {title, create_date, update_date, read, cover, content, tag, account_nick} = this.elements_todo;
	title.textContent = value.title;
	create_date.textContent = value.date_create;
	update_date.textContent = value.date_update;
	read.textContent = value.read;
	//cover.src = this.reactivedata.cover;
	content.innerHTML = value.content;
	tag.reactiverender_for(value.tags, function(tag){
		this.innerText = tag.name;
	});
	account_nick.textContent = value.accounts[0].nick;
}
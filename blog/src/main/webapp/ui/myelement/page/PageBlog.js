import {getTemplate} from "@/reactiveframework.js";
import apipath from "@/apipath.js";
getTemplate(import.meta.url, "page.html").then((templateDocument)=>{
	PageBlog.template = templateDocument.getElementById("page-blog");
});
export default function PageBlog(){
	const _this = Reflect.construct(HTMLElement, [], PageBlog);
	_this.initShadowRoot(PageBlog);
	_this.shadowRoot.querySelector("background-image").setAttribute("src", "./ui/resource/page-blog.png");
	const tags=_this.shadowRoot.querySelector("#tags"), keyword=_this.shadowRoot.querySelector("[name='keyword']"), accounts=_this.shadowRoot.getElementById("accounts");
	accounts.addEventListener("click", function(e){
		if(!e.target.classList.contains("account")) return;
		_this.reactiverender({account_cur: e.target.reactivedata.datavalue});
	});
	tags.addEventListener("click", function(e){
		if(e.target == this) return;
		e.target.classList.toggle("selected");
		_this.reactiverender({blogs: [{account: _this.reactivedata.datavalue.account_cur, requestbody: {tags: Array.from(this.querySelectorAll(".selected")).map(t=>t.reactivedata.datavalue)}}]});
	});
	keyword.addEventListener("change", function(e){
		_this.reactiverender({blogs: [{account: _this.reactivedata.datavalue.account_cur, requestbody: {keyword: this.value}}]});
	});
	_this.elements_todo = {
		navigation: _this.querySelector("[slot='navigation']"),
		bloghome: window.router.Ns_link_page.get("./blog/home"),
		blogabout: window.router.Ns_link_page.get("./blog/about"),
		board: _this.shadowRoot.getElementById("board"),
		account: _this.shadowRoot.querySelector(".account"),
		tag: tags.children[0], keyword, accounts
	};
	_this.reactiverender(null);
	return _this;
}
Object.setPrototypeOf(PageBlog.prototype, HTMLElement.prototype);
Object.setPrototypeOf(PageBlog, HTMLElement);
Object.defineProperty(PageBlog, "observedAttributes", {get: function() {return []}});
PageBlog.prototype.connectedCallback = function(){
	window.router.replace("./blog/home");
}
PageBlog.prototype.attributeChangedCallback = function(name, oldValue, newValue){

}
PageBlog.prototype.disconnectedCallback = function(){
}
PageBlog.prototype.adoptedCallback = function(){
}
PageBlog.prototype.reactiverender = async function(delta, value){
	const {navigation:el_navigation, bloghome:el_bloghome, blogabout:el_blogabout, board:el_board, accounts:el_accounts, account:el_account, tag:el_tag, keyword:el_keyword} = this.elements_todo;
	if(delta.blogs) for(let blog of value.blogs){
		const blog_value = value.map_number_blog.get(blog.account.number);
		if(blog_value===undefined){
			value.map_number_blog.set(blog.account.number, this.reactivedata.update_property(
				{
					requestbody:{tags:[], keyword:"", pagesize:2, account:blog.account},
					tags: fetch(apipath.path_api_tags, {
						method: "PUT", headers: {"Content-Type": "application/json"},
						body: JSON.stringify([blog.account])}).then((response)=>response.json()
					)},
				blog, {isprimary:false, requestbody:{isprimary:false}}
			));
			el_account.reactiverender_for(value.map_number_blog.values().map(blog=>blog.account), function(account){this.innerText = account.number+"："+account.nick;});
		}else{
			value.map_number_blog.set(blog.account.number,
				this.reactivedata.update_property(blog_value, blog, {isprimary:false, requestbody:{isprimary:false}})
			);
		}
	}
	const blogcur_value = value.map_number_blog.get(value.account_cur.number);
	if(delta.account_cur){
		if(value.account_cur.number===null){
			this.shadowRoot.getElementById("main").classList.add("global");
		}else{
			el_navigation.reactiverender(value.account_cur);
			this.shadowRoot.getElementById("main").classList.remove("global");
			el_blogabout.reactiverender(value.account_cur.profile);
		}
		el_accounts.firstElementChild.innerHTML="当前账号："+value.account_cur.number+"："+value.account_cur.nick;
		for(let a of el_accounts.children) if(a.reactivedata?.datavalue.number==value.account_cur.number) a.classList.add("account-cur"); else a.classList.remove("account-cur");
	}
	if(delta.account_cur || delta.blogs.find(blog=>blog.account.number==value.account_cur.number)){//blog切换、或当前blog被更改
		el_board.reactiverender(blogcur_value, async function(blog){
			el_keyword.value = blog.requestbody.keyword;
			this.querySelector("#tags").classList.add("loading");
			el_tag.reactiverender_for(await blog.tags, function(tag){
				this.firstElementChild.innerText = tag.name;
				this.lastElementChild.innerText = tag.article_count;
				if(blog.requestbody.tags.find(t=>t.name==tag.name)) this.classList.add("selected");
				else this.classList.remove("selected");
			});
			this.querySelector("#tags").classList.remove("loading");
		});
		el_bloghome.reactiverender({requestbody: blogcur_value.requestbody});
	}
}

PageBlog.prototype.RDCLASS = function(){
	this.construction = {
		isprimary: false,
		map_number_blog: {data_default: new Map()},
		account_cur: {data_default: {number: null}},
		data_default: {
			map_number_blog: null,
			account_cur: null,
			blogs: null,
		}
	};
	Object.defineProperty(this.construction, "blogs", {
		get: function(){switch(this.keypath.split(".")[1]){
			case "datadelta": return {isprimary: false, data_default: [{account: {number: null}}]};
			case "datavalue": return {isprimary: true, data_default: [{account: {number: null}}]};
		}}
	});
	return this;
}
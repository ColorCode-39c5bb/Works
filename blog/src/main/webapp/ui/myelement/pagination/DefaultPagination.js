import {getTemplate} from "@/reactiveframework.js";
getTemplate(import.meta.url, "pagination.html").then((templateDocument)=>{
	DefaultPagination.template = templateDocument.getElementById("default-pagination");
});
export default function DefaultPagination(){
	const _this = Reflect.construct(HTMLElement, [], DefaultPagination);
	_this.initShadowRoot(DefaultPagination);
	_this.elements_todo = {
		actionbutton: _this.shadowRoot.querySelectorAll(".actionbutton"),
		pager: _this.shadowRoot.querySelector(".pager"),
	}
	_this.elements_todo.actionbutton.forEach(button=>button.addEventListener("click", function(e){
		let detail = undefined;
		switch(button.id){
			case "prev": detail="prev"; break;
			case "next": detail="next"; break;
		}
		this.dispatchEvent(new CustomEvent("pagechange", {composed: true, bubbles: true, detail}));
	}));
	return _this;
}
Object.setPrototypeOf(DefaultPagination.prototype, HTMLElement.prototype);
Object.setPrototypeOf(DefaultPagination, HTMLElement);
Object.defineProperty(DefaultPagination, "observedAttributes", {get: function() {return ["value"]}});
DefaultPagination.prototype.connectedCallback = function(){

}
DefaultPagination.prototype.attributeChangedCallback = function(name, oldValue, newValue){

}
DefaultPagination.prototype.disconnectedCallback = function(){

}
DefaultPagination.prototype.adoptedCallback = function(){

}
DefaultPagination.prototype.reactiverender = function(delta, value){
	const {pager: el_pager} = this.elements_todo;
	if(Object.keys(value).length == 3){
		el_pager.reactiverender_for(
			Array.from(
				Array(value.pagercount),
				(_, i)=>value.page-Math.floor(value.pagercount/2)+i
			),
			function(page){
				if(1<=page && page<=value.totalpage) this.innerText = page;
				else this.innerText = "";
				if(page==value.page) this.classList.add("currentpage");
				else this.classList.remove("currentpage");
			}
		);
	}
}

DefaultPagination.prototype.RDCLASS = function(){
	this.construction = {
		isprimary: false
	}
	return this;
}
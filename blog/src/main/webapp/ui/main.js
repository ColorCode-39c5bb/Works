
import NotSlotted from "@/myelement/NotSlotted.js";
import AppMain from "@/myelement/AppMain.js";
import BackgroundImage from "@/myelement/BackgroundImage.js";
	import ImageLoadAnimation from "@/myelement/loadanimation/ImageLoadAnimation.js";
import NavigationBar from "@/myelement/NavigationBar.js";
	import NavigationPage from "@/myelement/navigationpage/NavigationPage.js";
import TextTyping from "@/myelement/TextTyping.js";
import PageHome from "@/myelement/page/PageHome.js";
import PageAbout from "@/myelement/page/PageAbout.js";
import PageArticle from "@/myelement/page/PageArticle.js";
import PageBlog from "@/myelement/page/PageBlog.js";
	import DefaultPagination from "@/myelement/pagination/DefaultPagination.js";
	import BlogNavigation from "@/myelement/page/BlogNavigation.js";
	import BlogHome from "@/myelement/page/blog/BlogHome.js";
		import ArticleCard from "@/myelement/ArticleCard.js";
	import BlogAbout from "@/myelement/page/blog/BlogAbout.js";
		import AboutCard from "@/myelement/AboutCard.js";

import Router from "@/Router.js";
import config_route from "@/config/config_route.js";
window.router = new Router(config_route);
window.router.replace("./");

import {react} from "@/reactiveframework.js";
react([
NotSlotted,
AppMain,
BackgroundImage,
	ImageLoadAnimation,
NavigationBar,
	NavigationPage,
TextTyping,
PageHome,
PageAbout,
PageArticle,
PageBlog,
	DefaultPagination,
	BlogNavigation,
	BlogHome,
		ArticleCard,
	BlogAbout,
		AboutCard,
]);
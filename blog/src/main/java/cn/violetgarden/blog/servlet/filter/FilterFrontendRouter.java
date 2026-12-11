package cn.violetgarden.blog.servlet.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

public class FilterFrontendRouter implements Filter {

	private String fallbackHtml;

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		// 从 <init-param> 中获取参数，例如 /WEB-INF/views/index.html 或 /index.html
		this.fallbackHtml = filterConfig.getInitParameter("fallbackHtml");
		if (this.fallbackHtml == null || this.fallbackHtml.trim().isEmpty()) {
			throw new ServletException("缺少必要的 init-param: fallbackHtml");
		}
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		RequestDispatcher dispatcher = req.getRequestDispatcher(fallbackHtml);
		dispatcher.forward(request, response);
	}

	@Override
	public void destroy() {
		// 无需清理
	}
}
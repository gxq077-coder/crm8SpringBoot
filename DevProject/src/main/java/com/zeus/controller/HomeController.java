package com.zeus.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

//화면으로 부터 요청을 받으면 반응을 한다.
@Controller
public class HomeController {
	
	//1.브라우저에서 "/"로 요청하면 home() 작동이 된다.>> (view에서 sc.home();과 같음)
	@RequestMapping(value = "/")
	public String home() {
		//2.List<Student> 작업을 하고, 해당 데이터를 home.jsp에 전달한다.>> view에 전달한다.
		
		//3.브라우저 화면에 보여줄 home.jsp을 콜한다.>> view화면
		return "home";
	}
		
		@RequestMapping(value = "/member")
		public String member() {
			//2.List<Student> 작업을 하고, 해당 데이터를 home.jsp에 전달한다.>> view에 전달한다.
			
			//3.브라우저 화면에 보여줄 home.jsp을 콜한다.>> view화면
			return "member";	
		
	}
	
}

package org.cloud.emp.controller;

import java.util.List;

import org.cloud.emp.dto.EmpDto;
import org.cloud.emp.service.EmpService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/emp")
public class EmpController {
	
	private final EmpService empService;
	
	@GetMapping("/empList.do")
	public String selectEmpList(Model model) {
		log.info("[controller] 목록 조회 페이지 요청!");
		List<EmpDto> empList = empService.selectEmpList();
		model.addAttribute("empList", empList);
		return "emp/empList";
	}
	
	@GetMapping("/openInsertEmp.do")
	public String openInsertEmp() {
		return "emp/empInsert";
	}
	
	@PostMapping("/insertEmp.do")
	public String insertEmp(EmpDto empDto) {
		empService.insertEmp(empDto);
		return "redirect:/emp/empList.do";
	}
	
	@GetMapping("/empDetail.do")
	public String selectEmpDetail(@RequestParam("empno") int empno, Model model) {
		log.info("[Controller] 사원 상세 조회 => 사원번호 : {}", empno);
		EmpDto emp = empService.selectEmpDetail(empno);
		model.addAttribute("emp", emp);
		return "emp/empDetail";
	}
	
	/*스프링 부트 내부규칙
	 * 단순한 타입: String, int, Integer, Date 등은 어노테이션이 없으면 @RequestParam으로 인식한다.
	 * 복잡한 타입: EmpDto, MemberVo 등은 어노테이션이 없으면 @ModelAttribute로 인식한다.
	 * 
	 *@PostMapping("/updateEmp.do")
	 *public String updateEmp(HttpServletRequest req){ 
	 * int empno = Integer.parseInt(req.getParameter("empno"));
	 *  ...모두 파라미터로 받고..
	 *  
	 * EmpDto empDto = new EmpDto();
	 * empDto.setEmpno(empno);
	 *  ...empDto에 모두 등록... 
	 *  
	 *  empService.updateEmp(empDto);
	 *  return "redirect:/emp/empDetail.do?empno=" + empDto.getEmpno();
	 *} 
	 * 
	 * */
	
	
	@PostMapping("/updateEmp.do")
	public String updateEmp(@ModelAttribute EmpDto empDto) {
		empService.updateEmp(empDto);
		return "redirect:/emp/empDetail.do?empno=" + empDto.getEmpno();
	}
	
	@GetMapping("/deleteEmp.do")
	public String deleteEmp(@RequestParam("empno") int empno) {
		empService.deleteEmp(empno);
		return "redirect:/emp/empList.do";
	}
}





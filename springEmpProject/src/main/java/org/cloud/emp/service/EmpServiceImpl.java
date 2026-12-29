package org.cloud.emp.service;

import java.util.List;

import org.cloud.emp.dto.EmpDto;
import org.cloud.emp.mapper.EmpMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmpServiceImpl implements EmpService {

	private final EmpMapper empMapper;
	
	@Transactional(readOnly = true)
	@Override
	public List<EmpDto> selectEmpList() {
		// TODO Auto-generated method stub
		log.info("selectEmpList() 실행");
		return empMapper.selectEmpList();
	}
	
	@Transactional
	@Override
	public void insertEmp(EmpDto empDto) {
		// TODO Auto-generated method stub
		log.info("사원등록 ==> 사원번호: {}, 이름 {} ", empDto.getEmpno(), empDto.getEname());
		empMapper.insertEmp(empDto);
	}
	
	@Transactional(readOnly = true)
	@Override
	public EmpDto selectEmpDetail(int empno) {
		// TODO Auto-generated method stub
		log.info("[MyBatis] 사원 상세 조회 : {}", empno);
		return empMapper.selectEmpDetail(empno);
	}
	
	@Transactional
	@Override
	public void updateEmp(EmpDto empDto) {
		// TODO Auto-generated method stub
		log.info("[MyBatis] 사원 정보 수정 => 사원번호 : {}", empDto.getEmpno());
		empMapper.updateEmp(empDto);
	}
	
	@Transactional
	@Override
	public void deleteEmp(int empno) {
		// TODO Auto-generated method stub
		empMapper.deleteEmp(empno);
	}
}









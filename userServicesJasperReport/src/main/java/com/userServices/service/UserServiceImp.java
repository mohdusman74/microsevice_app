package com.userServices.service;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import com.userServices.dto.userDto;
import com.userServices.entity.User;
import com.userServices.exceptions.ResourceNotFoundException;
import com.userServices.repository.UserRepository;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class UserServiceImp implements UserServiceRepository {
	@Autowired
	UserRepository userRepository;

	Logger logger = LoggerFactory.getLogger(UserServiceImp.class);

	@Override
	public User saveUser(User user) {

//		String rendumUserId = UUID.randomUUID().toString();
//		user.setUserId(user.getUserId());
		return userRepository.save(user);

	}

	@Override
	public List<User> getAllUser() {
		List<User> users = userRepository.findAll();
		String path = "";
		// load file and compile it
		try {
			userDto dto = new userDto();
			List<Map<String, Object>> dtoList = new ArrayList<>();

			for (User user : users) {
				Map<String, Object> mapData = new HashMap<>();
				mapData.put("userId", user.getUserId());
				mapData.put("name", user.getName());
				mapData.put("email", user.getEmail());
				mapData.put("about", user.getAbout());
				mapData.put("createDate", String.valueOf(new Date()));
//				dto.setUserId(user.getUserId());
//				dto.setName(user.getName());
//				dto.setEmail(user.getEmail());
//				dto.setAbout(user.getAbout());
//				dto.setCreateDate(String.valueOf(new Date()));
				dtoList.add(mapData);
				dto = new userDto();
			}

			File file = ResourceUtils.getFile("classpath:User.jrxml");
			JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
			JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dtoList);
			Map<String, Object> perameters = new HashMap<String, Object>();
			perameters.put("createBy", "java Reports");
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, perameters, dataSource);
			JasperExportManager.exportReportToPdfFile(jasperPrint, "User.pdf");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return users;
	}

	@Override
	public User getUser(int userId) {
		User user = userRepository.findById(userId).orElseThrow(
				() -> new ResourceNotFoundException("user with given id is not found on server !! :" + userId));

		return user;
	}

	@Override
	public int deleteUser(int id) {
		boolean user = userRepository.existsById(id);

		if (user) {
			userRepository.deleteById(id);
		} else {
			return 0;
		}
//		System.out.println(user.getName());
		return 1;
	}

	@Override
	public User updateUser(User user) {
		return null;
	}

}

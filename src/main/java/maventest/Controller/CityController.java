package maventest.Controller;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import maventest.utils.DBUtils;

@Controller
public class CityController {
	@RequestMapping(value = "/hello1", method = RequestMethod.GET)
	public String helloWorld(Model model) {
		model.addAttribute("Hello", "HELLOWORLD");

		Connection con = null;
		try {
			con = DBUtils.getConnection("ACCESS");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		DBUtils.closeConnection(con);

		return "HelloWorld";
	}
	
	@RequestMapping(value = "/city", method = RequestMethod.GET)
	public String cityForm(Model model) {

		Connection con = null;
		try {
			con = DBUtils.getConnection("ACCESS");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		DBUtils.closeConnection(con);
	
	    return "City";
	}
	
	@RequestMapping(value = "/CountryCode", method = RequestMethod.POST)
	public String findByCountryCode(String countryCode,Model model) {
		model.addAttribute("countryCode", countryCode);
		
		try {
			

			// 檢核參數
			if (StringUtils.isBlank(countryCode)) {
				model.addAttribute("errMsg", " 請填入contryCode!");
				throw new Exception("error");
			}
			
			// 取得 access 的連線
			Connection con = DBUtils.getConnection("access");
			
			StringBuffer sqlSb = new StringBuffer();
			sqlSb.append("SELECT * ");
			sqlSb.append("from city ");
			sqlSb.append("where CountryCode = '");
			sqlSb.append(countryCode);
			sqlSb.append("' ");
			
			
			List<Map<String, String>> rsList = DBUtils.queryDataByStatement(sqlSb.toString(), con);
			
			for (Map<String, String> maps : rsList) {
				System.out.println(maps.get("ID"));
				System.out.println(maps.get("NAME"));
				System.out.println(maps.get("COUNTRYCODE"));
				System.out.println(maps.get("DISTRICT"));
				System.out.println(maps.get("POPULATION"));
			}
			
			model.addAttribute("rsData", rsList);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return "City";
	}
	
}
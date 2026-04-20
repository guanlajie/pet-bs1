package com.project.demo.controller;

import com.project.demo.entity.PetInformation;
import com.project.demo.service.PetInformationService;
import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;


/**
 * 宠物信息：(PetInformation)表控制层
 *
 */
@RestController
@RequestMapping("/pet_information")
public class PetInformationController extends BaseController<PetInformation, PetInformationService> {

    /**
     * 宠物信息对象
     */
    @Autowired
    public PetInformationController(PetInformationService service) {
        setService(service);
    }



    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
        Map<String,Object> paramMap = service.readBody(request.getReader());
        this.addMap(paramMap);
        return success(1);
    }
    /**
     * 小程序端调用：获取相似宠物推荐
     */
    @GetMapping("/recommend")
    public Map<String, Object> getRecommendList(@RequestParam("petId") Integer petId) {
        List<PetInformation> recommendList = service.getRecommendations(petId);
        return success(recommendList);
    }


}

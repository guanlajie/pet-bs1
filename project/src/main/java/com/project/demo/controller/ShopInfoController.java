package com.project.demo.controller;

import com.project.demo.controller.base.BaseController;
import com.project.demo.entity.ShopInfo;
import com.project.demo.service.ShopInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Map;

/**
 * 商家店铺信息：(ShopInfo)表控制层
 */
@RestController
@RequestMapping("/shop_info")
public class ShopInfoController extends BaseController<ShopInfo, ShopInfoService> {

    @Autowired
    public ShopInfoController(ShopInfoService service) {
        setService(service);
    }

    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
        Map<String, Object> paramMap = service.readBody(request.getReader());
        this.addMap(paramMap);
        return success(1);
    }
}

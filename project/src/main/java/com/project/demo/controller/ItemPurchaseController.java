package com.project.demo.controller;

import com.project.demo.entity.ItemPurchase;
import com.project.demo.service.ItemPurchaseService;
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
 * 物品购买：(ItemPurchase)表控制层
 *
 */
@RestController
@RequestMapping("/item_purchase")
public class ItemPurchaseController extends BaseController<ItemPurchase, ItemPurchaseService> {

    /**
     * 物品购买对象
     */
    @Autowired
    public ItemPurchaseController(ItemPurchaseService service) {
        setService(service);
    }



    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
        Map<String,Object> paramMap = service.readBody(request.getReader());
        this.addMap(paramMap);
        return success(1);
    }


}

package com.project.demo.service;

import com.project.demo.entity.PetInformation;
import com.project.demo.service.base.BaseService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PetInformationService extends BaseService<PetInformation> {

    /**
     * 基于宠物特征的相似度推荐算法
     */
    public List<PetInformation> getRecommendations(Integer currentPetId) {

        // 1. 使用你项目中 BaseService 自带的 selectBaseList 方法执行 SQL 查询当前宠物
        String sql1 = "SELECT * FROM `pet_information` WHERE `pet_information_id` = " + currentPetId;
        List<PetInformation> currentPets = this.selectBaseList(sql1);
        if (currentPets == null || currentPets.isEmpty()) {
            return new ArrayList<>();
        }
        PetInformation currentPet = currentPets.get(0);

        // 2. 查询其他待领养的宠物 (排除当前宠物)
        String sql2 = "SELECT * FROM `pet_information` WHERE `pet_information_id` != " + currentPetId + " AND `adoption_status` = '待领养'";
        List<PetInformation> allOtherPets = this.selectBaseList(sql2);

        Map<PetInformation, Integer> scoreMap = new HashMap<>();

        // 3. 计算特征相似度得分
        for (PetInformation pet : allOtherPets) {
            int similarityScore = 0;
            // 品种相同 +50分
            if (pet.getPet_breed() != null && pet.getPet_breed().equals(currentPet.getPet_breed())) {
                similarityScore += 50;
            }
            // 分类相同 +30分
            if (pet.getPet_classification() != null && pet.getPet_classification().equals(currentPet.getPet_classification())) {
                similarityScore += 30;
            }
            // 年龄相同 +10分
            if (pet.getPet_age() != null && pet.getPet_age().equals(currentPet.getPet_age())) {
                similarityScore += 10;
            }
            scoreMap.put(pet, similarityScore);
        }

        // 4. 按得分降序排序
        List<Map.Entry<PetInformation, Integer>> entryList = new ArrayList<>(scoreMap.entrySet());
        entryList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // 5. 取 Top 4 且得分大于0的宠物
        List<PetInformation> resultList = new ArrayList<>();
        for (int i = 0; i < Math.min(4, entryList.size()); i++) {
            if (entryList.get(i).getValue() > 0) {
                resultList.add(entryList.get(i).getKey());
            }
        }
        return resultList;
    }
}

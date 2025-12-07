package com.example.loginp.dto.sign;

import com.example.loginp.entity.sign.CmUserEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmUserDTO {

    private String oid;

    private String userId;

    private String name;

    private String password;

    private String email;

    private String handPhone;

    private String passwordSalt;

    private LocalDateTime passwordChangeTime;

    private String birth;

    private String gender;

    private String useYn;

    private String status;

    private String etcColumn1;

    private String etcColumn2;

    private String etcColumn3;

    private String etcColumn4;

    private String customInfo;

    private LocalDateTime startTime;

    private LocalDateTime endTime;


    private LocalDateTime insertTime;

    private String insertUser;

    private LocalDateTime updateTime;

    private String updateUser;

    private LocalDateTime deleteTime;

    private String deleteUser;


    public static CmUserDTO convertToDto(CmUserEntity entity){
        CmUserDTO dto = new CmUserDTO();
        dto.setOid(entity.getOid());
        dto.setUserId(entity.getUserId());
        dto.setName(entity.getName());
        dto.setPassword(entity.getPassword());
        dto.setEmail(entity.getEmail());
        dto.setHandPhone(entity.getHandPhone());
        dto.setPasswordSalt(entity.getPasswordSalt());
        dto.setBirth(entity.getBirth());
        dto.setGender(entity.getGender());
        dto.setUseYn(entity.getUseYn());
        dto.setStatus(entity.getStatus());
        dto.setEtcColumn1(entity.getEtcColumn1());
        dto.setEtcColumn2(entity.getEtcColumn2());
        dto.setEtcColumn3(entity.getEtcColumn3());
        dto.setEtcColumn4(entity.getEtcColumn4());
        dto.setCustomInfo(entity.getCustomInfo());
        dto.setStartTime(entity.getStartTime());
        dto.setEndTime(entity.getEndTime());

        return dto;
    }
}

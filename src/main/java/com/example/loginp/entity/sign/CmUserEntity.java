package com.example.loginp.entity.sign;

import com.example.loginp.dto.sign.CmUserDTO;
import com.example.loginp.entity.common.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="hoyo_cm_user")
public class CmUserEntity  extends BaseEntity {

    @Id
    @Column(name = "oid", nullable=false, unique=true,updatable=false, length = 255)
    private String oid;

    @Column(name = "user_id", nullable=false, unique=true,updatable=false, length = 255)
    private String userId;

    @Column(name = "name")
    private String name;

    @Column(name = "password")
    private String password;

    @Column(name = "email")
    private String email;

    @Column(name = "hand_phone")
    private String handPhone;

    @Column(name = "password_salt")
    private String passwordSalt;

    @Column(name = "password_change_time")
    private LocalDateTime passwordChangeTime;

    @Column(name = "birth")
    private String birth;

    @Column(name = "gender")
    private String gender;

    @Column(name = "use_yn")
    private String useYn;

    @Column(name = "status")
    private String status;

    @Column(name = "etc_column1")
    private String etcColumn1;

    @Column(name = "etc_column2")
    private String etcColumn2;

    @Column(name = "etc_column3")
    private String etcColumn3;

    @Column(name = "etc_column4")
    private String etcColumn4;

    @Column(name = "custom_info")
    private String customInfo;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;


    public static CmUserEntity convertToEntity(CmUserDTO dto){
        CmUserEntity entity = new CmUserEntity();
        entity.setOid(UUID.randomUUID().toString());
        entity.setUserId(dto.getUserId());
        entity.setName(dto.getName());
        entity.setPassword(dto.getPassword());
        entity.setEmail(dto.getEmail());
        entity.setHandPhone(dto.getHandPhone());
        entity.setPasswordSalt(dto.getPasswordSalt());
        entity.setBirth(dto.getBirth());
        entity.setGender(dto.getGender());
        entity.setUseYn(dto.getUseYn());
        entity.setStatus(dto.getStatus());
        entity.setEtcColumn1(dto.getEtcColumn1());
        entity.setEtcColumn2(dto.getEtcColumn2());
        entity.setEtcColumn3(dto.getEtcColumn3());
        entity.setEtcColumn4(dto.getEtcColumn4());
        entity.setCustomInfo(dto.getCustomInfo());
        entity.setStartTime(dto.getStartTime());
        entity.setEndTime(dto.getEndTime());

        return entity;
    }


}

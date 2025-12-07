package com.example.loginp.service.sign;

import com.example.loginp.consts.UserType;
import com.example.loginp.dto.sign.CmUserDTO;
import com.example.loginp.entity.sign.CmUserEntity;
import com.example.loginp.repository.CmUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ui.Model;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;

public class AbstractSignService implements SignService {

    @Autowired
    protected CmUserRepository cmUserRepository;

    @Value("${html.default.page}")
    private String indexPage;

    @Value("${html.sign.page:}")
    private String signForm;

    @Value("${url.sign.add:}")
    private String actionUrl;

    @Override
    public String signGet(Model model, HttpServletRequest request, HttpServletResponse response) {
        model.addAttribute("actionUrl", actionUrl);
        return signForm;
    }

    @Override
    public String signPost(Model model, HttpServletRequest request, HttpServletResponse response) {
        String user_id = request.getParameter("userId");
        CmUserEntity entity = cmUserRepository.findByUserId(user_id);
        if(entity == null){
            CmUserDTO dto = new CmUserDTO();
            dto.setUserId(user_id);
            dto.setName(request.getParameter("name"));
            dto.setPassword(request.getParameter("password"));
            dto.setEmail(request.getParameter("email"));
            dto.setHandPhone(request.getParameter("handPhone"));
            dto.setBirth(request.getParameter("birth"));
            dto.setGender(request.getParameter("gender"));
            dto.setUseYn(UserType.Y);
            dto.setStatus(UserType.ACTIVE);

            CmUserEntity userEntity = CmUserEntity.convertToEntity(dto);

            cmUserRepository.save(userEntity);

            return indexPage;
        }

        return signForm;
    }
}

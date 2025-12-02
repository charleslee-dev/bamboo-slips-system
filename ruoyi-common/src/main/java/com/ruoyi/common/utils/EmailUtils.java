package com.ruoyi.common.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.util.Date;

@Component
public class EmailUtils {
    @Value("${spring.mail.username}")
    private String mailUsername;

    @Resource
    private JavaMailSender javaMailSender;

    public void sendAuditNotice(String email, String realName) {
        String msg = "<h3>尊敬的" + realName + "：</h3>" +
                "感謝您選擇簡牘學術資源數據共享平臺並成爲我們的用戶!<br><br>" +
                "請使用您的用戶名、手機號碼或電子郵箱<a href='https://jdsjk.nwnu.edu.cn/html/login.html'>前往登錄</a><br><br>" +
                "為確保賬號安全，請遵循以下建議：<br>" +
                " - 定期更改密碼<br>" +
                " - 不要與他人共享您的賬號信息<br>" +
                " - 使用強密碼（包含字母、數字和特殊字符）<br><br>" +
                "如果您有任何的疑問或需要幫助，請隨時聯係我們的客服團隊。<br><br>" +
                "再次感謝您選擇簡牘學術資源數據共享平臺，期待爲您提供優質的服務！<br><br>" +
                "此致<br>" +
                "<div style='margin-left: 10px'>敬禮！</div><br>" +
                "簡牘學術資源數據共享平臺<br>" +
                "客服聯係方式：<a href='mailto:shuzijiandu@163.com'>shuzijiandu@163.com</a>";
        String subject = "歡迎加入簡牘學術資源數據共享平臺，您的賬號已注冊成功！";
        send(email, subject, msg);
    }

    public void sendAuditCancelNotice(String email, String realName, String reason) {
        String msg = "<h3>尊敬的" + realName + "：</h3>" +
                "很遺憾您的帳號審核未通過，具體原因請參考以下内容：<br><br>" +
                "<div style='background: grey; padding: 20px'>" + reason + "</div><br>" +
                "根據以上原因，您可以選擇重新注冊賬號，還可以通過郵件或微信交流群進行咨詢。<br>" +
                "再次感謝您選擇簡牘學術資源數據共享平臺，期待爲您提供優質的服務！<br><br>" +
                "簡牘學術資源數據共享平臺<br>" +
                "客服聯係方式：<a href='mailto:shuzijiandu@163.com'>shuzijiandu@163.com</a>";
        String subject = "簡牘學術資源數據共享平臺賬號審核未通過";
        send(email, subject, msg);
    }

    public void sendRegisterCode(String email, String code) {
        String msg = "<h1>確認您的郵件地址</h1><br>" +
                "請填寫以下驗證碼完成郵箱驗證（10分鐘内有效）<br><br>" +
                "<h1>驗證碼：" + code + "</h1><br><br>" +
                "<a href='https://jdsjk.nwnu.edu.cn'>簡牘學術資源數據共享平臺</a>";
        String subject = "簡牘學術資源數據共享平臺注冊驗證碼";
        send(email, subject, msg);
    }

    public void sendForgetPwdCode(String email, String realName, String code) {
        String msg = "<h1>您好，" + realName + "：</h1><br>" +
                "請填寫以下驗證碼完成密碼重置（10分鐘内有效）<br><br>" +
                "<h1>驗證碼：" + code + "</h1><br><br>" +
                "<a href='https://jdsjk.nwnu.edu.cn'>簡牘學術資源數據共享平臺</a>";
        String subject = "簡牘學術資源數據共享平臺密碼重置驗證碼";
        send(email, subject, msg);
    }

    /**
     * 发送普通邮件
     *
     * @param email 收件人邮箱
     */
    private void send(String email, String subject, String msg) {
        //创建邮件对象
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true);

            message.setSubject(subject);
            message.setFrom(mailUsername);
            message.setTo(email);
            message.setSentDate(new Date());
            message.setText(msg,true);
            //邮件发送
            javaMailSender.send(mimeMessage);
            System.out.println("郵件發送成功！");
        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("郵件發送失敗：" + e.getMessage());
        }
    }

}

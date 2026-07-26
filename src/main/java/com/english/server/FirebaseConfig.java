package com.english.server;


import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import javax.annotation.PostConstruct;
import java.io.InputStream;

@Configuration
@Slf4j
public class FirebaseConfig {

    @PostConstruct
    public void init() {
        try {
            // FirebaseApp이 이미 초기화되어 있는지 확인 (중복 초기화 방지)
            if (FirebaseApp.getApps().isEmpty()) {

                InputStream serviceAccount = new ClassPathResource("serviceAccountKey.json").getInputStream();

                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                        .build();

                // 2. 이 코드가 실행되어야 [DEFAULT] App이 생성됩니다.
                FirebaseApp.initializeApp(options);
                
            }
        } catch (Exception e) {
          
            e.printStackTrace();
        }
    }
}
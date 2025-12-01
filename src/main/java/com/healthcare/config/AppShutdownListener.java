package com.healthcare.config;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.stereotype.Component;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;

@Component
public class AppShutdownListener implements ApplicationListener<ContextClosedEvent>{
	
	@Autowired
    private SessionFactory sessionFactory;

    @Override
    public void onApplicationEvent(ContextClosedEvent event) {
        try {
            System.out.println("=== Closing Hibernate SessionFactory ===");
            if (sessionFactory != null) {
                sessionFactory.close();
            }

            System.out.println("=== Stopping MySQL Cleanup Thread ===");
            AbandonedConnectionCleanupThread.checkedShutdown();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
}

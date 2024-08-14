package com.dash.SpringClientDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class RestartController {

    @Autowired
    private ApplicationContext applicationContext;

    @GetMapping ("/restart")
    public RedirectView restart() {
        Thread restartThread = new Thread(() -> {
            try {
                // Delay to allow the response to be sent back before restarting
                Thread.sleep(1000);

                // Trigger the shutdown of the application
                SpringApplication.exit(applicationContext, () -> 0);

                // Restart the application with the same context
                SpringApplication app = new SpringApplication(SpringClientDemoApplication.class);
                app.setWebApplicationType(WebApplicationType.SERVLET);
                app.run();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Set the thread as non-daemon to ensure it completes the task
        restartThread.setDaemon(false);
        restartThread.start();
        return new RedirectView("/restart.html");

    }
}

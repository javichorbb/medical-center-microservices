package centromedico.MicroProgramacionHorario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShutdownControl {

    @Autowired
    private ConfigurableApplicationContext ctx;

    @PostMapping("/shutdown")
    public String shutdown() {
        new Thread(() -> {
            try {
                Thread.sleep(150);
            } catch (InterruptedException ignored) {}
            ctx.close();
        }).start();
        return "Apagando MicroProgramacionHorario ordenadamente...";
    }
}
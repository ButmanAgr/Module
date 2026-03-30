package moduleSteps;

import io.cucumber.java.ru.И;

public class ModuleSt {
    @И("Шаг из модуля")
    public void onAction() {
        System.out.println("Привет!");
    }
    @И("Шаг из модуля2")
    public void onAction2() {
        System.out.println("Привет!");
    }
    @И("Шаг из модуля3")
    public void onAction3() {
        System.out.println("Привет!");
    }

}

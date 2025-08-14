import org.example.BonusService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BonusServiceTest {

    @Test
    public void testRegisteredUnderLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount1 = 1_000;
        boolean isRegistered1 = true;
        int expected1 = 30;
        //System.out.println("1. " + expected1 + " == ? == " + actual1);

        // вызываем целевой метод:
        int actual1 = service.calcBonus(amount1, isRegistered1);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected1, actual1);
    }

    @Test
    public void testUnregisteredUnderLimit() {
        BonusService service = new BonusService();
        // подготавливаем данные:
        long amount2 = 1_000_000;
        boolean isRegistered2 = false;
        int expected2 = 500;
        //System.out.println("2. " + expected2 + " == ? == " + actual2);

        // вызываем целевой метод:
        int actual2 = service.calcBonus(amount2, isRegistered2);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected2, actual2);
    }
}

import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    enum Game {
        Alive_Krot('K'),
        Dead_Krot('X'),
        EMPTY('o');
        char value;

        Game(char value) {
            this.value = value;
        }
    }

    enum Player {
        KROT("Крот"),
        USER("Игрок"),
        INITALL("Неизвестно");
        String value;

        Player(String value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        Game[][] userField, krotField;
        Player activePlayer, winner;
        activePlayer = Player.USER;
        winner = Player.INITALL;
        int fieldSize = 0;
        System.out.println("Введите размер поля: ");
        do {
            fieldSize = sc.nextInt();
        } while (fieldSize < 2);
        krotField = userField = new Game[fieldSize][fieldSize];
        for (int i = 0; i < fieldSize; i++) {
            for (int j = 0; j < fieldSize; j++) {
                krotField[i][j] = Game.EMPTY;
            }
        }
        System.out.println("Сколько минут будет идти игра? ");
        int time = sc.nextInt();
        int popalPoKroty = 0;
        int iMestoKrota = 0, jMestoKrota = 0;
        while (time != 0) {
            for (int j = 0; j < 1; j++) {
                do {
                    iMestoKrota = r.nextInt(0, fieldSize);
                    jMestoKrota = r.nextInt(0, fieldSize);
                } while (krotField[iMestoKrota][jMestoKrota] != Game.EMPTY);
                krotField[iMestoKrota][jMestoKrota] = Game.Alive_Krot;
            }
            System.out.println("Поле ");
            for (int i = 0; i < fieldSize; i++) {
                for (int j = 0; j < fieldSize; j++) {
                    System.out.print(krotField[i][j].value + " ");
                }
                System.out.println();
            }
            int iBoom = r.nextInt(0, fieldSize);
            int jBoom = r.nextInt(0, fieldSize);
            if (userField[iBoom][jBoom] != Game.Alive_Krot) {
                time--;
            }
            if (userField[iBoom][jBoom] == Game.Alive_Krot) {
                userField[iBoom][jBoom] = Game.Dead_Krot;
                popalPoKroty++;
                time--;
                System.out.println("Боньк!");
                for (int i = 0; i < userField.length ; i++) {
                    for (int j = 0; j < userField.length ; j++) {
                        System.out.print(userField[i][j].value + " ");
                    }
                    System.out.println();
                }
            }
            krotField[iMestoKrota][jMestoKrota] = Game.EMPTY;
        }
        System.out.println("Игрок попал по кроту: " + popalPoKroty);
    }
}
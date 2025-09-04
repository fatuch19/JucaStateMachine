public class Main {
    public enum MachineStatus {
        TRABALHANDO,
        COMENDO,
        DORMINDO;
    }
    public static void sleep(long mill){
        try {
            Thread.sleep(mill);
        } catch(InterruptedException e){
            Thread.currentThread()
                    .interrupt();
        }
    }
    public static void main(String[] args) {
        MachineStatus state = MachineStatus.TRABALHANDO;
        int hunger = 0;
        int fatigue = 0;
        while(true){
            switch (state) {
                case TRABALHANDO:
                    hunger += 2;
                    fatigue += 5;

                    System.out.println("Trabalhando...");
                    System.out.println("Fome: " + hunger);
                    System.out.println("Cansaço: " + fatigue);
                    sleep(2000);
                    if (hunger > 10) {
                        System.out.println("Bateu uma fome...");
                        state = MachineStatus.COMENDO;
                        sleep(2000);
                    } else if (fatigue > 50) {
                        System.out.println("Bateu um sono...");
                        state = MachineStatus.DORMINDO;
                        sleep(2000);
                    }
                    break;


                case COMENDO:
                    hunger -= 5;
                    hunger = Math.max(hunger, 0);
                    System.out.println("Comendo...");
                    System.out.println("Fome: " + hunger);
                    System.out.println("Cansaço: " + fatigue);
                    sleep(2000);
                    if (hunger == 0) {
                        System.out.println("Ufa já estou cheio...");
                        sleep(2000);

                        if (fatigue > 50) {
                            System.out.println("Bateu um sono...");
                            state = MachineStatus.DORMINDO;
                            sleep(2000);
                        } else {
                            System.out.println("Hora de volta ao trabalho!");
                            sleep(2000);
                            state = MachineStatus.TRABALHANDO;
                        }
                    }
                    break;
                case DORMINDO:
                    hunger += 1;
                    fatigue -= 10;
                    fatigue = Math.max(fatigue, 0);
                    System.out.println("Dormindo...");
                    System.out.println("Fome: " + hunger);
                    System.out.println("Cansaço: " + fatigue);
                    sleep(2000);
                    if(fatigue==0) {
                        System.out.println("Estou descansado...");
                        sleep(2000);
                        if (hunger > 10) {
                            System.out.println("Bateu uma fome...");
                            state = MachineStatus.COMENDO;
                            sleep(2000);
                        }
                        else {
                            System.out.println("Hora de volta ao trabalho!");
                            state = MachineStatus.TRABALHANDO;
                            sleep(2000);
                        }
                    }
                    break;
            }
        }
    }
}
public class Troll extends Fiende{

    private int styrka;

    Troll(String namn, int hälsa, int styrka){
        super(namn, hälsa);
        this.styrka=styrka;
    }

    public void förflyttning(){
        IO.println(namn+" flyttar sig");
    }

    @Override
    public void attack(){
        IO.println(namn+" Slår och gjorde "+styrka+" i skada");
    }

}

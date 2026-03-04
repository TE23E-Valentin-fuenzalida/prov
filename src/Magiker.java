public class Magiker extends Fiende{

    private int mana;

    Magiker(String namn, int hälsa, int mana){
        super(namn, hälsa);
        this.mana=mana;
    }

    public void förflyttning(){
        IO.println(namn+" flyttar sig");
    }

    @Override
    public void attack(){
        IO.println(namn+" Skuter mana-blixtar och gjorde "+mana+" i skada");
    }

}

public class Fiende {
    protected String namn;
    protected int hälsa;

    Fiende(String namn, int hälsa){
        this.namn=namn;
        this.hälsa=hälsa;
    }


    public void förflyttning(){
        IO.println(namn+" flyttar sig");
    }

    public void attack(){
        IO.println(namn+" attackerar");
    }
}

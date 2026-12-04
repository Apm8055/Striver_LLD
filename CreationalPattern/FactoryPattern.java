package CreationalPattern;

interface Logistics{
    void send();
}

class Road implements Logistics{
    @Override
    public void send(){
    }
}

class Air implements Logistics{
    @Override
    public void send(){
    }
}

class LogisticFactory{
    public static Logistics getLogistics(String mode){
        if(mode == "CreationalPattern.Air"){
            return new Air();
        }else{
            return new Road();
        }
    }
}

class LogisticService {
    public void send(String mode){
        Logistics logistics = LogisticFactory.getLogistics(mode);
        logistics.send();
    }
}

public class FactoryPattern {
    public static void main(String[] args) {

    }
}
package Object;

interface loggable{}

class HR implements loggable{
    int log;
    HR(int log){
        this.log = log;
    }
}

class Developer {
    int log;
    Developer(int log) {
        this.log = log;

    }
}

class LogCreation{
    void LogCreated(Object obj){
        if (obj instanceof loggable){
            System.out.println("Log created.");
        }else {
            System.out.println("Log not created.");
        }
    }
}

public class log {
    public static void main(String[] args) {
        HR u1 = new HR(24);
        Developer u2 = new Developer(5);
        LogCreation log = new LogCreation();
        log.LogCreated(u1);
        log.LogCreated(u2);
    }
}

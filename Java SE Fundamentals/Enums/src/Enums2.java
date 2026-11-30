public class Enums2 {
    public enum Level{
        LOW(0),
        MEDIUM(1),
        HARD(2);

        private int priority;

        public int getPriority(){
            return priority;
        }

        Level(int priority){
            this.priority = priority;
        }
    }
}

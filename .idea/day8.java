public  class day8 {

    enum LANGUAGES{
        EN("English"),
        GR("German"),
        JP("Japanese"),
        TM("Tamil");

        String value;

        LANGUAGES(String value){
            this.value=value;
        }
    }

    static void main() {
        System.out.println(LANGUAGES.EN.value);
    }
}
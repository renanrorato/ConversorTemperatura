public class ConversorTemperaturaPadrao implements ConversorTemperatura{

    @Override
    public float celsiusParaFahrenheight(float celsius) {
        double temperaturaF= (celsius * 1.8) + 32;
        System.out.println("A temperatura em Fahrenheight é: " +temperaturaF+"°F");
        return 0;
    }

    @Override
    public float fahrenheightParaCelsius(float fahrenheight) {
        double temepraturaC = (fahrenheight - 32) / 1.8;
        System.out.println("A temperatura em Celcius é: " + temepraturaC+"°C");
        return 0;
    }
}

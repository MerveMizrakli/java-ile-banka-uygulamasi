public class Cikis implements Durum{
    @Override
    public void handle(Context context) {
        System.out.println("Menüden çıkılıyor. Hoşça kalın :(");
        System.exit(0);
    }
}

//statü 0 olarak ayarlandı yani kullanıcı cıkış yaptığı sırada program da sonlanacak.
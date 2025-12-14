package edu.microservice.tahilSystem.config;

import edu.microservice.tahilSystem.model.BlogPost;
import edu.microservice.tahilSystem.model.Grain;
import edu.microservice.tahilSystem.repository.BlogPostRepository;
import edu.microservice.tahilSystem.repository.GrainRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

@Configuration
public class AppConfig implements WebMvcConfigurer {

    // Resimlerin kaydedileceği dış klasör yolu
    public static String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads";

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Hem classpath'teki (varsayılan) hem de dış klasördeki (yeni yüklenen) resimleri sun
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/")
                .addResourceLocations("file:" + UPLOAD_DIR + "/");
    }

    @Bean
    CommandLineRunner dataSeeder(GrainRepository grainRepository, BlogPostRepository blogPostRepository) {
        return args -> {
            // Grain verilerini yükle
            if (grainRepository.count() == 0) {
                Grain wheat = new Grain(null, "Buğday", -3.02, new BigDecimal("13.55"), "/images/bugday.jpg",
                    "Anadolu'nun bereketli topraklarında yetişen, yüksek protein ve gluten değerine sahip birinci sınıf buğdaydır. Un sanayisinin vazgeçilmezi olan bu ürün, özellikle ekmek, bisküvi ve makarna yapımında tercih edilmektedir. Hasat sonrası modern silolarda, nem ve sıcaklık kontrolü altında depolanmıştır. Laboratuvar analizlerine göre hektolitre ağırlığı ve sedimantasyon değerleri standartların üzerindedir.");
                
                Grain corn = new Grain(null, "Mısır", 0.83, new BigDecimal("11.07"), "/images/misir.jpg", 
                    "Yüksek nişasta oranına sahip, sarı renkli ve iri taneli mısır çeşididir. Hem yem sanayisinde (kanatlı ve büyükbaş hayvan yemi) hem de endüstriyel alanda (nişasta, glikoz şurubu üretimi) yoğun talep görmektedir. Kurutma işlemi profesyonel tesislerde yapılmış olup, aflatoksin riski minimize edilmiştir. Enerji değeri yüksek, besleyici bir tahıl ürünüdür.");
                
                Grain barley = new Grain(null, "Arpa", 0.95, new BigDecimal("12.58"), "/images/arpa.jpg", 
                    "İki sıralı, dolgun taneli ve ince kabuklu yapısıyla öne çıkan, maltlık kalitesi yüksek arpa türüdür. Bira ve malt sanayisinin yanı sıra, yüksek besin değeri sayesinde yem rasyonlarında da kritik bir rol oynar. Lif oranı dengeli, protein seviyesi ideal aralıktadır. Borsamızda işlem gören bu ürün, yerli üretim olup son hasat dönemine aittir.");

                grainRepository.saveAll(Arrays.asList(wheat, corn, barley));
            }

            // Blog verilerini yükle
            if (blogPostRepository.count() == 0) {
                BlogPost post1 = new BlogPost(null, "Tarımda Dijital Dönüşüm ve Verimlilik",
                    "Teknolojinin tarım sektörüne entegrasyonu, verimlilik artışından sürdürülebilirliğe kadar birçok fayda sağlıyor. Akıllı sensörler, drone'lar ve veri analitiği gibi modern araçlar, çiftçilerin daha bilinçli kararlar almasına olanak tanıyor. Bu yazıda, dijital tarımın temel bileşenlerini ve bu teknolojilerin gelecekteki potansiyelini inceliyoruz.",
                    "Ayşe", "Yılmaz", "ayse@mail.com", "Kadın", LocalDate.now().minusDays(5), "/images/arpa.jpg",
                    "Teknolojinin tarım sektörüne entegrasyonu, verimlilik artışından sürdürülebilirliğe kadar birçok fayda sağlıyor...");

                BlogPost post2 = new BlogPost(null, "Buğday Piyasasında Son Gelişmeler",
                    "Küresel iklim değişiklikleri ve arz-talep dengesindeki oynamalar, buğday fiyatlarını doğrudan etkiliyor. Uzmanlar, önümüzdeki çeyrek için temkinli bir iyimserlik içinde. Özellikle Karadeniz havzasındaki jeopolitik gelişmeler ve Kuzey Amerika'daki kuraklık endişeleri, piyasaların ana gündem maddeleri arasında yer alıyor. Yatırımcıların ve üreticilerin bu dinamikleri yakından takip etmesi büyük önem taşıyor.",
                    "Zeliha", "Arslan", "zeliha@mail.com", "Kadın", LocalDate.now().minusDays(2), "/images/bugday.jpg",
                    "Küresel iklim değişiklikleri ve arz-talep dengesindeki oynamalar, buğday fiyatlarını doğrudan etkiliyor...");

                blogPostRepository.saveAll(Arrays.asList(post1, post2));
            }
        };
    }
}

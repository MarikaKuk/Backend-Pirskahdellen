package backend.pirskahdellen;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import backend.pirskahdellen.domain.AppUser;
import backend.pirskahdellen.domain.AppUserRepository;
import backend.pirskahdellen.domain.Craft;
import backend.pirskahdellen.domain.CraftRepository;
import backend.pirskahdellen.domain.Maincategory;
import backend.pirskahdellen.domain.MaincategoryRepository;
import backend.pirskahdellen.domain.Status;
import backend.pirskahdellen.domain.StatusRepository;
import backend.pirskahdellen.domain.Subcategory;
import backend.pirskahdellen.domain.SubcategoryRepository;

@SpringBootApplication
public class PirskahdellenApplication {

	private static final Logger log = LoggerFactory.getLogger(PirskahdellenApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PirskahdellenApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(AppUserRepository userRepository, MaincategoryRepository maincategoryRepository,
			SubcategoryRepository subcategoryRepository, StatusRepository statusRepository,
			CraftRepository craftRepository) {
		return (args) -> {
			log.info("Create basic and admin users");
			// user/user, admin/admin
			AppUser basicUser = new AppUser("user", "$2a$10$akoXERqqxz6p2XsSuY6HX.9hc0mJKpq2IN44qyF2vZ2.wxGvErGWS",
					"USER");
			AppUser adminUser = new AppUser("admin", "$2a$10$5FRwC5CeMBdp9vCeBwl2WupdG9av6CwAePDQbuD5lMVjs2I7e8E.y",
					"ADMIN");
			userRepository.save(basicUser);
			userRepository.save(adminUser);

			log.info("create a couple of maincategories");
			Maincategory crafts = new Maincategory("Käsityöt");
			Maincategory sports = new Maincategory("Liikunnat");
			Maincategory jollies = new Maincategory("Iloittelut");

			maincategoryRepository.save(crafts);
			maincategoryRepository.save(sports);
			maincategoryRepository.save(jollies);

			log.info("create some subcategories");
			Subcategory knitting = new Subcategory("Neulominen", crafts);
			Subcategory sewing = new Subcategory("Ompelu", crafts);
			Subcategory crochet = new Subcategory("Virkkaus", crafts);
			Subcategory theater = new Subcategory("Teatteri", jollies);
			Subcategory museum = new Subcategory("Museo", jollies);
			Subcategory dancing = new Subcategory("Tanssiminen", jollies);
			Subcategory games = new Subcategory("Pelailu", jollies);

			subcategoryRepository.save(knitting);
			subcategoryRepository.save(sewing);
			subcategoryRepository.save(crochet);
			subcategoryRepository.save(theater);
			subcategoryRepository.save(museum);
			subcategoryRepository.save(dancing);
			subcategoryRepository.save(games);

			log.info("create two statuses");
			Status plan = new Status("Suunnitelma");
			Status done = new Status("Valmis");

			statusRepository.save(plan);
			statusRepository.save(done);

			log.info("Create some crafts");
			craftRepository
					.save(new Craft("Oranssi-keltainen kesämekko", "Röyhelömekko leveällä helmalla",
							"Suuri Käsityö 2/2018", sewing,
							plan));
			craftRepository.save(new Craft("Pitsi oranssin mekon selkään", "Levikepitsi oranssin mekon selkään",
					"Kauneimmat pitsit s. 125", crochet, done));
			craftRepository
					.save(new Craft("Vihreän kukkamekon lyhennys", "Emmyn mekon pelkkä lyhennys, muuten ok", sewing,
							plan));
			craftRepository.save(new Craft("Virkattu mekko", "Virkattu mekko isoäidinneliöistä", crochet, done));

		};
	}

}

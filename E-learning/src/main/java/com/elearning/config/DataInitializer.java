package com.elearning.config;

import com.elearning.entity.Course;
import com.elearning.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final CourseRepository courseRepository;

    @Override
    public void run(String... args) {
        if (courseRepository.count() == 0) {
            log.info("Initialisation des cours de démonstration...");

            List<Course> courses = List.of(
                Course.builder()
                    .titre("Java pour les Débutants - Maîtrisez les Fondamentaux")
                    .description("Apprenez Java de zéro avec des exemples concrets. Ce cours couvre les bases de la programmation orientée objet, les collections, les flux, et les bonnes pratiques. Idéal pour toute personne souhaitant démarrer une carrière en développement logiciel.")
                    .imageUrl("https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=800&auto=format&fit=crop&q=60")
                    .videoUrl("https://www.youtube.com/embed/eIrMbAQSU34")
                    .categorie("Java")
                    .duree("12h 30min")
                    .niveau("Débutant")
                    .build(),

                Course.builder()
                    .titre("Spring Boot 3 - Développez des APIs REST Professionnelles")
                    .description("Maîtrisez Spring Boot 3 et créez des APIs REST robustes. Vous apprendrez Spring Security, Spring Data JPA, la gestion des exceptions, les tests unitaires et l'intégration, ainsi que le déploiement sur le cloud.")
                    .imageUrl("https://images.unsplash.com/photo-1555066931-4365d14bab8c?w=800&auto=format&fit=crop&q=60")
                    .videoUrl("https://www.youtube.com/embed/9SGDpanrc8U")
                    .categorie("Java")
                    .duree("18h 45min")
                    .niveau("Intermédiaire")
                    .build(),

                Course.builder()
                    .titre("Développement Web Moderne avec HTML, CSS & JavaScript")
                    .description("Créez des sites web modernes et responsives avec les dernières technologies web. Apprenez Flexbox, CSS Grid, les animations CSS, JavaScript ES6+ et les bonnes pratiques du développement frontend professionnel.")
                    .imageUrl("https://images.unsplash.com/photo-1547658719-da2b51169166?w=800&auto=format&fit=crop&q=60")
                    .videoUrl("https://www.youtube.com/embed/G3e-cpL7ofc")
                    .categorie("Web")
                    .duree("15h 20min")
                    .niveau("Débutant")
                    .build(),

                Course.builder()
                    .titre("Python - Data Science et Machine Learning")
                    .description("Plongez dans le monde de la Data Science avec Python. Ce cours couvre NumPy, Pandas, Matplotlib, Scikit-learn et les algorithmes de machine learning. Construisez des modèles prédictifs et analysez des données réelles.")
                    .imageUrl("https://images.unsplash.com/photo-1526379879527-8559ecfcaec0?w=800&auto=format&fit=crop&q=60")
                    .videoUrl("https://www.youtube.com/embed/rfscVS0vtbw")
                    .categorie("Python")
                    .duree("22h 10min")
                    .niveau("Intermédiaire")
                    .build(),

                Course.builder()
                    .titre("React.js - Créez des Applications Web Dynamiques")
                    .description("Maîtrisez React.js et construisez des interfaces utilisateur modernes. Vous apprendrez les Hooks, le Context API, Redux, React Router, et comment intégrer votre frontend avec une API REST Spring Boot.")
                    .imageUrl("https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=800&auto=format&fit=crop&q=60")
                    .videoUrl("https://www.youtube.com/embed/bMknfKXIFA8")
                    .categorie("Web")
                    .duree("20h 00min")
                    .niveau("Intermédiaire")
                    .build(),

                Course.builder()
                    .titre("Docker & Kubernetes - Déployez vos Applications en Production")
                    .description("Apprenez à containeriser vos applications avec Docker et à les orchestrer avec Kubernetes. Ce cours pratique vous guidera à travers la création d'images Docker, la gestion de clusters K8s, et le déploiement CI/CD en production.")
                    .imageUrl("https://images.unsplash.com/photo-1605745341112-85968b19335b?w=800&auto=format&fit=crop&q=60")
                    .videoUrl("https://www.youtube.com/embed/pg19Z8LL06w")
                    .categorie("DevOps")
                    .duree("14h 55min")
                    .niveau("Intermédiaire")
                    .build()
            );

            courseRepository.saveAll(courses);
            log.info("✅ {} cours insérés avec succès.", courses.size());
        } else {
            log.info("Les cours existent déjà en base de données. Initialisation ignorée.");
        }
    }
}

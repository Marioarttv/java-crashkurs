package de.phl.crashkurs.k30;

import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

/**
 * Hilfen für die Prüftests von Kapitel 30. Diese Datei ist fertig und bleibt unverändert.
 * Sie startet DEINE Testklasse mit einer bestimmten Fassung der Preise oder des Trockners.
 */
final class K30Pruefung {

    private K30Pruefung() {
    }

    /** Startet die Testklasse (voller Name) mit den gegebenen Fassungen und gibt die Zusammenfassung zurück. */
    static TestExecutionSummary starte(String testklasse, Supplier<WashPrice> preise, Supplier<Dryer> trockner) {
        Supplier<WashPrice> preiseVorher = Laundry.washFactory;
        Supplier<Dryer> trocknerVorher = Laundry.dryerFactory;
        Laundry.washFactory = preise;
        Laundry.dryerFactory = trockner;
        try {
            LauncherDiscoveryRequest anfrage = LauncherDiscoveryRequestBuilder.request().selectors(selectClass(testklasse)).build();
            Launcher launcher = LauncherFactory.create();
            SummaryGeneratingListener zuhoerer = new SummaryGeneratingListener();
            launcher.execute(anfrage, zuhoerer);
            return zuhoerer.getSummary();
        } finally {
            Laundry.washFactory = preiseVorher;
            Laundry.dryerFactory = trocknerVorher;
        }
    }

    /** Mit der richtigen Fassung. */
    static TestExecutionSummary richtig(String testklasse) {
        return starte(testklasse, StandardWashPrice::new, StandardDryer::new);
    }

    /** Die Namen der roten Tests, durch Komma getrennt. */
    static String roteTests(TestExecutionSummary s) {
        return s.getFailures().stream().map(f -> f.getTestIdentifier().getDisplayName()).collect(Collectors.joining(", "));
    }

    private static Set<String> rot(TestExecutionSummary s) {
        return s.getFailures().stream().map(f -> f.getTestIdentifier().getUniqueId()).collect(Collectors.toSet());
    }

    /**
     * Erwischt die Testklasse die fehlerhafte Fassung? Es zählen nur Tests, die mit der richtigen Fassung grün sind:
     * Ein Test, der immer rot ist, erwischt nichts.
     */
    static boolean erwischt(String testklasse, Supplier<WashPrice> preise, Supplier<Dryer> trockner) {
        Set<String> immerRot = rot(richtig(testklasse));
        Set<String> rotHier = rot(starte(testklasse, preise, trockner));
        rotHier.removeAll(immerRot);
        return !rotHier.isEmpty();
    }
}

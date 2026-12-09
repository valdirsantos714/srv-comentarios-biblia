package com.valdirsantos714.biblia.comentarios.mapper;

import com.valdirsantos714.biblia.comentarios.exception.ApiException;
import com.valdirsantos714.biblia.comentarios.exception.ErrorCode;
import org.springframework.http.HttpStatus;

import java.text.Normalizer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

public final class BibleBookMapper {

    private static final Pattern NON_ASCII = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
    private static final Map<String, Integer> NAME_TO_BOOK_NUMBER;

    static {
        Map<String, Integer> map = new HashMap<>();

        // Antigo Testamento
        register(map, 10,  "genesis", "gn", "gen");
        register(map, 20,  "exodo", "ex");
        register(map, 30,  "levitico", "lv", "lev");
        register(map, 40,  "numeros", "nm", "num");
        register(map, 50,  "deuteronomio", "dt", "deut");
        register(map, 60,  "josue", "js", "jos");
        register(map, 70,  "juizes", "jz", "juiz");
        register(map, 80,  "rute", "rt", "rut");
        register(map, 90,  "1 samuel", "1sm", "1 sm", "i samuel", "primeiro samuel");
        register(map, 100, "2 samuel", "2sm", "2 sm", "ii samuel", "segundo samuel");
        register(map, 110, "1 reis", "1rs", "1 rs", "i reis", "primeiro reis");
        register(map, 120, "2 reis", "2rs", "2 rs", "ii reis", "segundo reis");
        register(map, 130, "1 cronicas", "1cr", "1 cr", "i cronicas", "primeiro cronicas");
        register(map, 140, "2 cronicas", "2cr", "2 cr", "ii cronicas", "segundo cronicas");
        register(map, 150, "esdras", "ed", "esd");
        register(map, 160, "neemias", "ne", "neem");
        register(map, 190, "ester", "et", "est");
        register(map, 220, "jo", "job");
        register(map, 230, "salmos", "salmo", "sl", "slm", "sal");
        register(map, 240, "proverbios", "pv", "prov");
        register(map, 250, "eclesiastes", "ec", "ecl");
        register(map, 260, "canticos", "cantares", "ct", "cant");
        register(map, 290, "isaias", "is");
        register(map, 300, "jeremias", "jr", "jer");
        register(map, 310, "lamentacoes", "lm", "lam");
        register(map, 330, "ezequiel", "ez", "ezeq");
        register(map, 340, "daniel", "dn", "dan");
        register(map, 350, "oseias", "os");
        register(map, 360, "joel", "jl");
        register(map, 370, "amos", "am");
        register(map, 380, "obadias", "ob", "abd");
        register(map, 390, "jonas", "jn", "jon");
        register(map, 400, "miqueias", "mq", "miq");
        register(map, 410, "naum", "na");
        register(map, 420, "habacuque", "hc", "hab");
        register(map, 430, "sofonias", "sf", "sof");
        register(map, 440, "ageu", "ag");
        register(map, 450, "zacarias", "zc", "zac");
        register(map, 460, "malaquias", "ml", "mal");

        // Novo Testamento
        register(map, 470, "mateus", "mt", "mat");
        register(map, 480, "marcos", "mc", "mar");
        register(map, 490, "lucas", "lc", "luc");
        register(map, 500, "joao", "jo", "joo");
        register(map, 510, "atos", "at");
        register(map, 520, "romanos", "rm", "rom");
        register(map, 530, "1 corintios", "1co", "1 co", "i corintios", "primeiro corintios");
        register(map, 540, "2 corintios", "2co", "2 co", "ii corintios", "segundo corintios");
        register(map, 550, "galatas", "gl", "gal");
        register(map, 560, "efesios", "ef", "efes");
        register(map, 570, "filipenses", "fp", "fl", "fil");
        register(map, 580, "colossenses", "cl", "col");
        register(map, 590, "1 tessalonicenses", "1ts", "1 ts", "1te", "i tessalonicenses");
        register(map, 600, "2 tessalonicenses", "2ts", "2 ts", "2te", "ii tessalonicenses");
        register(map, 610, "1 timoteo", "1tm", "1 tm", "i timoteo", "primeiro timoteo");
        register(map, 620, "2 timoteo", "2tm", "2 tm", "ii timoteo", "segundo timoteo");
        register(map, 630, "tito", "tt", "tit");
        register(map, 640, "filemom", "fm", "flm");
        register(map, 650, "hebreus", "hb", "heb");
        register(map, 660, "tiago", "tg", "tg");
        register(map, 670, "1 pedro", "1pe", "1 pe", "1pd", "i pedro", "primeiro pedro");
        register(map, 680, "2 pedro", "2pe", "2 pe", "2pd", "ii pedro", "segundo pedro");
        register(map, 690, "1 joao", "1jo", "1 jo", "i joao", "primeiro joao");
        register(map, 700, "2 joao", "2jo", "2 jo", "ii joao", "segundo joao");
        register(map, 710, "3 joao", "3jo", "3 jo", "iii joao", "terceiro joao");
        register(map, 720, "judas", "jd", "jud");
        register(map, 730, "apocalipse", "ap", "apoc", "revelacao");

        NAME_TO_BOOK_NUMBER = Collections.unmodifiableMap(map);
    }

    private BibleBookMapper() {}

    private static void register(Map<String, Integer> map, int bookNumber, String... aliases) {
        map.put(String.valueOf(bookNumber), bookNumber);
        for (String alias : aliases) {
            map.put(normalize(alias), bookNumber);
        }
    }

    public static Optional<Integer> toBookNumber(String bookInput) {
        if (bookInput == null || bookInput.isBlank()) {
            return Optional.empty();
        }
        String normalized = normalize(bookInput);
        return Optional.ofNullable(NAME_TO_BOOK_NUMBER.get(normalized));
    }

    public static int toBookNumberOrThrow(String bookInput) {
        if (bookInput == null || bookInput.isBlank()) {
            throw new ApiException(
                    ErrorCode.SRV_COMENTARIOS_001,
                    HttpStatus.BAD_REQUEST
            );
        }

        return toBookNumber(bookInput)
                .orElseThrow(() -> new ApiException(
                        ErrorCode.SRV_COMENTARIOS_002,
                        HttpStatus.NOT_FOUND
                ));
    }

    public static String normalize(String input) {
        String s = Normalizer.normalize(input.trim().toLowerCase(), Normalizer.Form.NFD);
        s = NON_ASCII.matcher(s).replaceAll("");
        s = s.replaceAll("^([123])(?:o|a|\\.|-|º|ª)\\s*", "$1 ");
        s = s.replaceAll("^iii\\s+", "3 ");
        s = s.replaceAll("^ii\\s+", "2 ");
        s = s.replaceAll("^i\\s+", "1 ");
        s = s.replaceAll("[^a-z0-9\\s]", " ");
        s = s.replaceAll("\\s+", " ").trim();
        return s;
    }
}
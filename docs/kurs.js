/* Java-Crashkurs: gemeinsame Technik aller Seiten. Keine Bibliotheken, kein Build-Schritt.
   Eine Kapitelseite lädt diese Datei und ruft am Ende Kurs.start({ ... }) auf.
   Die Schnittstelle ist in ../README.md (Abschnitt „Technik“) beschrieben. */
var Kurs = (function () {
  'use strict';

  /* ---------- Kapitelliste: die einzige Stelle, an der Kapitel stehen ---------- */

  var TEILE = [
    { id: 'A', titel: 'Die ersten Schritte' },
    { id: 'B', titel: 'Klassen und Objekte' },
    { id: 'C', titel: 'Den Ablauf steuern' },
    { id: 'D', titel: 'Wenn etwas schiefgeht' },
    { id: 'E', titel: 'Alles zusammen' },
    { id: 'F', titel: 'Genauer hinsehen' },
    { id: 'G', titel: 'Sammlungen' },
    { id: 'H', titel: 'Eigene Klassen entwerfen' },
    { id: 'I', titel: 'Vererbung und Interfaces' },
    { id: 'J', titel: 'Lambdas und Streams' },
    { id: 'K', titel: 'Modellieren und Testen' },
    { id: 'L', titel: 'Alles zusammen 2' }
  ];
  var KAPITEL = [
    { nr: 1, titel: 'Dein erstes Programm', teil: 'A', aufgaben: 3, sichtbar: true },
    { nr: 2, titel: 'Variablen und Rechnen', teil: 'A', aufgaben: 3, sichtbar: true, stand: 2 },
    { nr: 3, titel: 'Methoden', teil: 'A', aufgaben: 3, sichtbar: true },
    { nr: 4, titel: 'Klassen und Objekte', teil: 'B', aufgaben: 3, sichtbar: true },
    { nr: 5, titel: 'Objekte benutzen', teil: 'B', aufgaben: 3, sichtbar: true, stand: 2 },
    { nr: 6, titel: 'static: einmal für alle', teil: 'B', aufgaben: 2, sichtbar: true },
    { nr: 7, titel: 'Entscheiden mit if und else', teil: 'C', aufgaben: 3, sichtbar: true, stand: 2 },
    { nr: 8, titel: 'Auswählen mit switch und enum', teil: 'C', aufgaben: 3, sichtbar: true, stand: 2 },
    { nr: 9, titel: 'Wiederholen mit while', teil: 'C', aufgaben: 3, sichtbar: true, stand: 2 },
    { nr: 10, titel: 'Zählen mit for, Arrays und Listen', teil: 'C', aufgaben: 3, sichtbar: true, stand: 2 },
    { nr: 11, titel: 'Exceptions', teil: 'D', aufgaben: 2, sichtbar: true },
    { nr: 12, titel: 'Wenn es rot wird', teil: 'D', aufgaben: 3, sichtbar: true },
    { nr: 13, titel: 'Alles zusammen', teil: 'E', aufgaben: 5, sichtbar: true, stand: 2 },
    // Erweiterung (KURSBLATT.md §2, VERTRAEGE.md): sichtbar: false heißt ausgeblendet, bis das Kapitel fertig geprüft ist.
    // Ausgeblendete Kapitel erscheinen nirgends (Liste, Startseite, Vor/Zurück) und werden nicht veröffentlicht.
    { nr: 14, titel: 'Datentypen genauer', teil: 'F', aufgaben: 3, sichtbar: true },
    { nr: 15, titel: 'Text und die Java-API', teil: 'F', aufgaben: 3, sichtbar: true },
    { nr: 16, titel: 'Listen gründlich', teil: 'G', aufgaben: 3, sichtbar: true },
    { nr: 17, titel: 'Warteschlange und Stapel', teil: 'G', aufgaben: 3, sichtbar: true },
    { nr: 18, titel: 'Set und Map', teil: 'G', aufgaben: 3, sichtbar: true },
    { nr: 19, titel: 'Klassen entwerfen', teil: 'H', aufgaben: 3, sichtbar: true },
    { nr: 20, titel: 'Objekte in Objekten', teil: 'H', aufgaben: 3, sichtbar: true },
    { nr: 21, titel: 'Unveränderlich und Optional', teil: 'H', aufgaben: 3, sichtbar: true },
    { nr: 22, titel: 'Vererbung', teil: 'I', aufgaben: 3, sichtbar: true },
    { nr: 23, titel: 'Abstrakte Klassen und Polymorphie', teil: 'I', aufgaben: 3, sichtbar: true },
    { nr: 24, titel: 'Interfaces', teil: 'I', aufgaben: 3, sichtbar: true },
    { nr: 25, titel: 'Eigene Generics und Iteratoren', teil: 'I', aufgaben: 3, sichtbar: true },
    { nr: 26, titel: 'Lambdas', teil: 'J', aufgaben: 3, sichtbar: true },
    { nr: 27, titel: 'Streams', teil: 'J', aufgaben: 3, sichtbar: true },
    { nr: 28, titel: 'Klassendiagramme', teil: 'K', aufgaben: 3, sichtbar: true },
    { nr: 29, titel: 'Sequenzdiagramme', teil: 'K', aufgaben: 2, sichtbar: true },
    { nr: 30, titel: 'Eigene Tests schreiben', teil: 'K', aufgaben: 3, sichtbar: true },
    { nr: 31, titel: 'Alles zusammen 2', teil: 'L', aufgaben: 5, sichtbar: true }
  ];
  function zwei(n) { return (n < 10 ? '0' : '') + n; }
  // stand: bei neu geschriebenen Aufgaben erhöhen, damit alte Häkchen (localStorage) nicht für die neuen Aufgaben gelten.
  KAPITEL.forEach(function (k) { k.datei = 'kapitel-' + zwei(k.nr) + '.html'; k.paket = 'k' + zwei(k.nr); k.merkname = k.paket + (k.stand ? '-s' + k.stand : ''); });

  /* Ausgeblendete Kapitel zeigt die Liste nur mit ?alle in der Adresse (zum Prüfen). */
  var ALLE = /[?&]alle\b/.test(location.search);
  function sichtbar(k, hier) { return k.sichtbar || ALLE || (hier && k.nr === hier); }

  /* ---------- kleine Helfer ---------- */

  function esc(s) { return String(s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;'); }
  function el(tag, cls, html) {
    var e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  function knopf(cls, html, aktion) { var b = el('button', cls, html); b.type = 'button'; if (aktion) b.onclick = aktion; return b; }
  function urteil(ausdruck, wert) {
    return '<code>' + esc(ausdruck) + '</code> ist <span class="urteil ' + (wert ? 'wahr' : 'falsch') + '">' + (wert ? 'wahr' : 'falsch') + '</span>';
  }
  function merken(key, val) { try { localStorage.setItem(key, val); } catch (e) {} }
  function holen(key) { try { return localStorage.getItem(key); } catch (e) { return null; } }
  var ZAHLWORT = ['keine', 'eine', 'zwei', 'drei', 'vier', 'fünf', 'sechs'];
  function zahlwort(n) { return ZAHLWORT[n] || String(n); }
  function liste(x) { return x == null ? [] : Array.isArray(x) ? x : [x]; }
  function wertVon(f, v) { return typeof f === 'function' ? f(v) : f; }
  /* Eine Kommazahl so, wie Java sie mit println (Double.toString) schreibt: 40.0, 12.5, 8.0E-4, 1.5E7, NaN.
     Für Werte im Speicher und Ausgaben: a.setze('sum', Kurs.javaZahl(sum)). */
  function javaZahl(x) {
    x = Number(x);
    if (isNaN(x)) return 'NaN';
    if (!isFinite(x)) return x > 0 ? 'Infinity' : '-Infinity';
    if (x === 0) return 1 / x < 0 ? '-0.0' : '0.0';
    var b = Math.abs(x);
    if (b >= 1e-3 && b < 1e7) { var s = String(x); return s.indexOf('.') < 0 ? s + '.0' : s; }
    var m = /^(-?\d)(?:\.(\d+))?e([+-]\d+)$/.exec(x.toExponential());  // kürzeste Ziffernfolge wie in Java 19+
    return m[1] + '.' + (m[2] || '0') + 'E' + Number(m[3]);
  }

  /* ---------- Code färben ---------- */

  var FARBEN = ['violett', 'orange', 'blau', 'pink', 'tuerkis', 'typ'];
  /* Feste Bedeutung im ganzen Kurs. Abweichungen nur laut Tabelle in KURSBLATT.md. */
  var LEGENDE_STANDARD = { violett: 'Schlüsselwort', orange: 'Bedingung', blau: 'Block', pink: 'Name', tuerkis: 'Wert', typ: 'Typ' };
  var legendeKapitel = {};

  /* Markierung im Zeilentext: «farbe:Text». Erlaubte Farben siehe FARBEN. */
  var MARK = /«(violett|orange|blau|pink|tuerkis|typ):([^»]*)»/g;
  function rein(z) { return String(z).replace(MARK, '$2'); }
  /* Zeilen ohne Farbmarken als ein Text (mit Zeilenumbruch am Ende), z. B. für eigene Dateien in java: { dateien: … } */
  function ohneMarken(zeilen) { return liste(zeilen).map(rein).join('\n') + '\n'; }

  /* Daten, die als HTML in die Seite gehen (titel, frage, text, sagt …): Ein Typparameter wie <Integer> oder <T> wäre
     für den Browser ein unbekanntes Element und verschwände ohne Spur. Im HTML &lt;Integer&gt; schreiben.
     Daten, die als Text gezeigt werden (Antwort t, Dateiname, Meldung): Dort erschiene &lt; oder <code> wörtlich. */
  var TYPPARAM = /<(?:\?[^>]*>|[A-Z][A-Za-z0-9_]*\s*(?:,[^<>]*)?>)/;
  var HTML_IN_TEXT = /&(?:lt|gt|amp|nbsp);|<\/?(?:code|b|i|em|strong|span|br|p)\b/;
  function pruefeHtml(wo, s) {
    if (typeof s !== 'string') return;
    var m = TYPPARAM.exec(s);
    if (m) fehlerMelden(wo + ' enthält ' + m[0] + ': Das verschluckt der Browser als HTML-Element. &lt;…&gt; schreiben');
  }
  function pruefeText(wo, s) {
    if (typeof s !== 'string') return;
    var m = HTML_IN_TEXT.exec(s);
    if (m) fehlerMelden(wo + ' enthält ' + m[0] + ', wird aber als Text gezeigt (wörtlich, nicht als HTML). < und > direkt schreiben, ohne Tags');
  }

  var KONTROLLWORT = 'if|else|while|for|switch|case|default|do|break|continue|try|catch|finally';
  var SCHLUESSEL = new RegExp('(//.*$)|("(?:[^"\\\\]|\\\\.)*")|\\b(' + KONTROLLWORT + ')\\b|\\b(int|double|long|char|String|boolean|return|public|private|protected|static|final|void|new|class|enum|interface|package|import|this|null|true|false|throw|throws)\\b', 'g');
  function grund(stueck) {
    return esc(stueck).replace(SCHLUESSEL, function (m, cm, str, wahl, kw) {
      if (cm) return '<span class="cm">' + cm + '</span>';
      if (str) return '<span class="str">' + str + '</span>';
      if (wahl) return '<span class="r-violett">' + wahl + '</span>';
      return '<span class="kw">' + kw + '</span>';
    });
  }
  function markiert(s) {
    var out = '', last = 0;
    s.replace(MARK, function (m, f, inhalt, pos) {
      out += grund(s.slice(last, pos)) + '<span class="r-' + f + '">' + grund(inhalt) + '</span>';
      last = pos + m.length;
      return m;
    });
    return out + grund(s.slice(last));
  }
  var BLOCKWORT = /\b(if|else|while|for|switch|do|try|catch|finally)\b/;
  /* Färbt eine Zeile. Kontrollwörter violett; die runde Klammer hinter if und while orange
     (nur in Zeilen ohne «»-Markierung); die geschweiften Klammern eines Kontrollblocks blau. */
  function farbe(zeile, info) {
    var wahl = BLOCKWORT.test(rein(zeile));
    info = info || { auf: wahl, zu: wahl };
    var vorn = '', hinten = '', m;
    if (info.zu && (m = /^(\s*)\}/.exec(zeile))) { vorn = m[1] + '<span class="r-blau">}</span>'; zeile = zeile.slice(m[0].length); }
    if (info.auf && (m = /\{(\s*)$/.exec(zeile))) { hinten = '<span class="r-blau">{</span>' + m[1]; zeile = zeile.slice(0, m.index); }
    if (zeile.indexOf('«') >= 0) return vorn + markiert(zeile) + hinten;
    var mitte = grund(zeile), wo = /\b(if|while)\b/.exec(zeile);
    if (wo) {
      var a = zeile.indexOf('(', wo.index), tiefe = 0, e = -1;
      for (var i = a; a >= 0 && i < zeile.length; i++) {
        if (zeile[i] === '(') tiefe++;
        if (zeile[i] === ')' && --tiefe === 0) { e = i; break; }
      }
      if (e > 0) mitte = grund(zeile.slice(0, a)) + '<span class="r-orange">' + grund(zeile.slice(a, e + 1)) + '</span>' + grund(zeile.slice(e + 1));
    }
    return vorn + mitte + hinten;
  }
  /* Baut einen Codeblock. opts: { start: erste Zeilennummer, klasse: zusätzliche CSS-Klasse } */
  function codeBlock(zeilen, opts) {
    if (typeof opts === 'string') opts = { klasse: opts };
    opts = opts || {};
    var div = el('div', 'code' + (opts.klasse ? ' ' + opts.klasse : '')), stapel = [];
    var start = opts.start || 1;
    zeilen.forEach(function (z, i) {
      var r = rein(z), wahl = BLOCKWORT.test(r), info = { auf: false, zu: false };
      var schliesst = /^\s*\}/.test(r), oeffnet = /\{\s*$/.test(r);
      if (schliesst) info.zu = stapel.pop() === 'wahl';
      var innen = !schliesst && stapel.length > 0 && stapel[stapel.length - 1] === 'wahl';
      if (oeffnet) { info.auf = wahl; stapel.push(wahl ? 'wahl' : 'sonst'); }
      var ln = el('div', 'ln' + (innen ? ' im-block' : ''));
      ln.innerHTML = '<span class="nr">' + (start + i) + '</span><span class="txt">' + (farbe(z, info) || ' ') + '</span>';
      div.appendChild(ln);
    });
    return div;
  }
  /* Legende mit den Farben, die in den gegebenen Elementen vorkommen. */
  function legende(elemente, eigene) {
    var namen = {}, k;
    for (k in LEGENDE_STANDARD) namen[k] = LEGENDE_STANDARD[k];
    for (k in legendeKapitel) namen[k] = legendeKapitel[k];
    if (eigene) for (k in eigene) namen[k] = eigene[k];
    var ul = el('ul', 'legende'), n = 0;
    FARBEN.forEach(function (f) {
      var da = liste(elemente).some(function (e) { return e.querySelector('.r-' + f); });
      if (da && namen[f]) { ul.appendChild(el('li', 'f-' + f, '<i></i>' + namen[f])); n++; }
    });
    return n ? ul : null;
  }

  /* ---------- Schritt-für-Schritt-Läufe ---------- */

  /* Werte im Speicher:
     Zahl oder Text  wird so gezeigt, wie er ist. Strings mit Anführungszeichen übergeben ('"Bello"'), double als Text ('5.0').
     null/undefined  „kein Wert“ (Variable angelegt, aber noch nichts gespeichert).
     Kurs.NULL       Javas null (die Variable zeigt auf kein Objekt).
     { ref: '1' }    zeigt auf die Karte mit der Nummer 1.
     { array: [..] } bzw. { liste: [..] }  Reihe von Fächern, nummeriert ab 0 (Elemente dürfen { ref } sein).
     { optional: w } Optional mit Wert w; { optional: null } leeres Optional (Optional.empty()).
     { lambda: 'n -> n > 2' }  Lambda oder Methodenreferenz als Wert (Markierungen «farbe:…» erlaubt). */
  var NULL = { ref: null };
  var laeufe = [];
  var SCHRITT_FELDER = ['z', 'datei', 'sagt', 'skip', 'vars', 'bereiche', 'laeuft', 'objekte', 'statisch', 'neu', 'aus', 'gibt', 'abbruch', 'teil'];

  function zeigeWert(w, neuZellen) {
    if (w === null || w === undefined) return { leer: true, html: 'kein Wert' };
    if (typeof w === 'object' && 'optional' in w) {
      if (w.optional === null || w.optional === undefined || w.optional === NULL) return { html: '<span class="huelle leer">Optional <i>leer</i></span>' };
      return { html: '<span class="huelle">Optional <span class="inhalt">' + zeigeWert(w.optional).html + '</span></span>' };
    }
    if (typeof w === 'object' && 'lambda' in w) return { html: '<span class="lambda-wert"><b>λ</b> ' + farbe(String(w.lambda)) + '</span>' };
    if (typeof w === 'object' && 'ref' in w) {
      if (w.ref === null) return { html: 'null' };
      return { html: '<span class="zeiger">→ <span class="marke">' + esc(w.ref) + '</span></span>' };
    }
    if (typeof w === 'object' && (w.array || w.liste)) {
      var werte = w.array || w.liste, html = '<span class="faecher">';
      if (!werte.length) html += '<span class="leer-liste">leer</span>';
      werte.forEach(function (x, i) {
        html += '<span' + (neuZellen && neuZellen.indexOf(i) >= 0 ? ' class="neu"' : '') + '>' + zeigeWert(x).html + '<small>' + i + '</small></span>';
      });
      return { html: html + '</span>', reihe: true };
    }
    return { html: esc(String(w)) };
  }
  function textVon(w) {
    if (w === null || w === undefined) return 'kein Wert';
    if (typeof w === 'object' && 'optional' in w) return w.optional === null || w.optional === undefined || w.optional === NULL ? 'Optional.empty' : 'Optional[' + textVon(w.optional) + ']';
    if (typeof w === 'object' && 'lambda' in w) return 'λ ' + rein(w.lambda).replace(/->/g, '→');  // → statt ->, damit es nicht wie ein Zeiger aussieht
    if (typeof w === 'object' && 'ref' in w) return w.ref === null ? 'null' : '->' + w.ref;
    if (typeof w === 'object' && (w.array || w.liste)) return (w.array ? 'array' : 'liste') + '[' + (w.array || w.liste).map(textVon).join(',') + ']';
    return String(w);
  }
  /* ---------- Sammlungen: Reihenfolge wie in Java 21 ----------
     HashSet und HashMap geben ihre Elemente nicht in der Reihenfolge des Einfügens aus, sondern nach dem Hashwert
     des Schlüssels: Fach = (h ^ (h >>> 16)) & (Kapazität - 1), im selben Fach in Einfügereihenfolge. Die Kapazität
     beginnt bei 16 und verdoppelt sich, sobald mehr als drei Viertel belegt sind (Entfernen verkleinert sie nicht).
     kurs.js rechnet das für Schlüssel vom Typ String ('"Anna"'), Integer (Zahl), Character ("'a'") und Boolean nach.
     ordnung: 'hash' (HashSet/HashMap, Standard), 'sortiert' (TreeSet/TreeMap), 'einfuegen' (LinkedHashSet/-Map, Queue),
     'angegeben' (Reihenfolge so, wie der Autor sie aus dem echten Java-Lauf abschreibt, z. B. bei eigenen Objekten).
     Nicht für Läufe mit Reihenfolge: Set.of, Map.of (Java mischt sie bei jedem Start anders), Enum- oder Objekt-Schlüssel
     in HashSet/HashMap ohne eigenes hashCode. */
  function javaText(w) {  // so, wie Java den Wert in toString einer Sammlung schreibt; null, wenn unbekannt (Objekt)
    if (w === NULL) return 'null';
    if (w === null || w === undefined) return null;
    if (typeof w === 'number' || typeof w === 'boolean') return String(w);
    if (typeof w === 'object') {
      if ('optional' in w) { if (w.optional === null || w.optional === NULL) return 'Optional.empty'; var t = javaText(w.optional); return t == null ? null : 'Optional[' + t + ']'; }
      return null;
    }
    var m = /^"(.*)"$/.exec(w) || /^'(.)'$/.exec(w);
    return m ? m[1] : String(w);
  }
  function javaHash(w) {
    if (typeof w === 'number' && Math.floor(w) === w) return w | 0;
    if (typeof w === 'boolean' || w === 'true' || w === 'false') return (w === true || w === 'true') ? 1231 : 1237;
    var m;
    if (typeof w === 'string' && (m = /^"(.*)"$/.exec(w))) { var h = 0; for (var i = 0; i < m[1].length; i++) h = (Math.imul(31, h) + m[1].charCodeAt(i)) | 0; return h; }
    if (typeof w === 'string' && (m = /^'(.)'$/.exec(w))) return m[1].charCodeAt(0);
    if (typeof w === 'string' && /^-?\d+$/.test(w)) return Number(w) | 0;
    return null;
  }
  function fachNr(w, kap) { var h = javaHash(w); return h == null ? null : (h ^ (h >>> 16)) & (kap - 1); }
  function alsZahl(w) { return typeof w === 'number' ? w : typeof w === 'string' && /^-?\d+(\.\d+)?$/.test(w) ? Number(w) : null; }
  function vergleiche(a, b) {  // natürliche Ordnung wie compareTo (Zahlen nach Wert, auch '10'; Text nach UTF-16-Zeichen)
    var za = alsZahl(a), zb = alsZahl(b);
    if (za !== null && zb !== null) return za - zb;
    var x = typeof a === 'string' ? javaText(a) : String(a), y = typeof b === 'string' ? javaText(b) : String(b);
    return x < y ? -1 : x > y ? 1 : 0;
  }
  function istObjekt(w) { return w && typeof w === 'object' && 'ref' in w && w.ref !== null; }
  /* Sortiert Einträge [{ k, nr }] (nr = Einfügenummer) wie Java sie durchläuft. Wirft einen Fehler bei unbekanntem Hash. */
  function javaOrdnung(eintraege, ordnung, kap) {
    var e = eintraege.slice();
    if (ordnung === 'sortiert' && e.some(function (x) { return istObjekt(x.k); })) return e;  // Objekte: Position kommt vom Autor (a.hinzu(id, w, pos))
    if (ordnung === 'sortiert') return e.sort(function (a, b) { return vergleiche(a.k, b.k); });
    if (ordnung === 'einfuegen' || ordnung === 'angegeben') return e;
    e.forEach(function (x) { x.fach = fachNr(x.k, kap); if (x.fach == null) throw new Error('Reihenfolge von ' + textVon(x.k) + ' in einem HashSet/HashMap ist unbekannt (nur String, Integer, Character, Boolean); ordnung: \'angegeben\' setzen und aus dem echten Lauf abschreiben'); });
    return e.sort(function (a, b) { return a.fach - b.fach || a.nr - b.nr; });
  }
  /* Java-Text einer Sammlung auf einer Karte ([a, b] oder {k=v}), null bei Objekten (dann prüft lauf-java.py die Reihenfolge nicht). */
  function sammlungText(o) {
    var teile, ok = true;
    function t(w) { var x = javaText(w); if (x == null) ok = false; return x; }
    if (o.map) teile = '{' + o.map.map(function (p) { return t(p[0]) + '=' + t(p[1]); }).join(', ') + '}';
    else if (o.menge || o.schlange) teile = '[' + (o.menge || o.schlange).map(t).join(', ') + ']';
    else return null;
    return ok ? teile : null;
  }

  /* Alle Werte eines Schritts als flache Liste Schlüssel → Text (für „neu“ und die Datenprüfung). */
  function flach(s) {
    var m = {};
    function wert(k, w) {
      m[k] = textVon(w);
      if (w && typeof w === 'object' && (w.array || w.liste)) (w.array || w.liste).forEach(function (x, i) { m[k + '[' + i + ']'] = textVon(x); });
    }
    if (s.bereiche) s.bereiche.forEach(function (b, i) { liste(b.vars).forEach(function (v) { wert(i + '/' + v[0], v[1]); }); });
    else liste(s.vars).forEach(function (v) { wert('0/' + v[0], v[1]); });
    liste(s.objekte).forEach(function (o) {
      m['#' + o.id] = o.klasse || o.titel;
      liste(o.attr).forEach(function (a) { wert(o.id + '.' + a[0], a[1]); });
      if (o.reihe) wert(o.id, { array: o.reihe });
      if (o.zeiger) m[o.id + '^'] = o.zeiger.name + '@' + o.zeiger.vor;
      if (o.methode) m[o.id + '.()'] = o.methode.klasse + '.' + o.methode.name;
      if (o.menge) o.menge.forEach(function (x) { m[o.id + '∋' + textVon(x)] = 'ja'; });
      if (o.map) o.map.forEach(function (p) { m[o.id + '[' + textVon(p[0]) + ']'] = textVon(p[1]); });
      if (o.schlange) { var n = {}; o.schlange.forEach(function (x) { var t = textVon(x); n[t] = (n[t] || 0) + 1; m[o.id + '∋' + t + '#' + n[t]] = 'ja'; }); }
      if (o.band) o.band.forEach(function (st, i) { m[o.id + '@' + i] = liste(st.werte).map(textVon).join(',') + '|' + liste(st.raus).map(textVon).join(','); });
    });
    liste(s.statisch).forEach(function (o) { liste(o.attr).forEach(function (a) { wert(o.klasse + '.' + a[0], a[1]); }); });
    return m;
  }

  /* Zustandsschreiber: baut die Schritte eines Laufs, ohne dass man den Speicher in jedem Schritt neu aufschreiben muss.
     var a = Kurs.ablauf();
     a.setze('points', 62);                 Variable im Bereich, der gerade läuft
     a.schritt(1, 'Text …');                 Momentaufnahme: Zeile 1 (der aktuellen Datei) ist gelb
     a.bereich('Dog(…)', 'Dog.java');        neuer Bereich (Methode/Konstruktor läuft); die Aufrufstelle wartet
     a.verlasse();                           Bereich endet, zurück zur wartenden Stelle
     a.objekt('1', 'Dog', [['name', '"Bello"']]);  a.attr('1', 'age', 13);
     a.statisch('Dog', 'count', 1);  a.aus('Text');  a.ausRot('Exception …');
     a.schritt(z, sagt, { skip: [..], abbruch: true, gibt: 7, neu: [..], datei: 'Main.java', teil: 'orange' });
     schritte: function (v) { …; return a.schritte; }

     Für die Kapitel ab 14 (Vorführung: pruefen/demo.html):
     a.setze('d', { ref: '1' }, 'Device');   dritter Wert: Typ der Variable (statischer Typ), erscheint als Rahmen am Namen
     a.objekt('1', 'DimmableLamp', [['id', '"L1"', 'Device'], ['on', false, 'Lamp'], ['level', 0]], { oben: ['Lamp', 'Device'] });
                                             Klassenkette: oben = Oberklassen, die nächste zuerst; drittes Feld eines Attributs =
                                             Klasse, die es deklariert (ohne Angabe: die Klasse selbst)
     a.methode('1', 'Lamp', 'describe()');   zeigt auf der Karte, aus welcher Klasse die laufende Methode kommt; a.methode('1', null) löscht
     a.menge('S', 'HashSet<String>');  a.hinzu('S', '"Anna"');  a.entferne('S', '"Anna"');      Set (opts: { ordnung: 'sortiert' } für TreeSet)
     a.map('M', 'HashMap<String, Integer>');  a.put('M', '"Anna"', 2);  a.entferne('M', '"Anna"');   Map
     a.schlange('Q', 'ArrayDeque<String>', []);  a.hintenRein('Q', w)  (offer/add)  a.vornRein('Q', w)  (push)
                                             a.vornRaus('Q')  (poll/pop/remove)  a.hintenRaus('Q')  (pollLast)
     a.band('B', 'Stream', ['names.stream()', 'filter(…)', 'map(…)', 'toList()'], ['"Ali"', '"Bea"']);
     a.schiebe('B', 0, 1, '"Ali"');  a.schiebe('B', 1, 2, '"Ali"', 3);  (von Station, nach Station, Wert, neuer Wert nach map)
     a.raus('B', 1, '"Bea"');                aussortiert an Station 1 (filter)
     a.station('B', 3, [2]);                  Werte einer Station ersetzen (Ergebnis von count/anyMatch an der Endstation)
     a.fuegeEin('L', 0, '"x"'); a.loescheFach('L', 1);   Liste: add(0, x), remove(1); Fächer rücken nach
     a.zeiger('L', 'it', 1);                  Iterator-Zeiger vor Fach 1 (next() liefert Fach 1); a.zeiger('L', null) entfernt ihn
     a.hinzu('S', { ref: '2' }, 0);           bei ordnung 'angegeben' oder 'sortiert' mit Objekten: Position angeben
     a.objekt('1', 'SmsNotifier', [], { interfaces: ['Notifier'] });  a.methode('1', 'Notifier', 'sendTwice()')   default-Methode
     a.aus(a.alsText('S'));                   Ausgabe von println(set) in der Reihenfolge, die die Karte zeigt
     Set und Map ordnen ihre Elemente selbst wie Java 21 (siehe javaOrdnung oben). */
  function ablauf() {
    var st = { bereiche: null, vars: [], objekte: [], statisch: [], aus: [], datei: null };
    var schritte = [], letzte = null;
    function kopie(x) { return JSON.parse(JSON.stringify(x)); }
    function aktVars() { return st.bereiche ? st.bereiche[st.bereiche.length - 1].vars : st.vars; }
    function setzeIn(liste_, name, wert, typ) {
      for (var i = 0; i < liste_.length; i++) if (liste_[i][0] === name) { liste_[i][1] = wert; if (typ) liste_[i][2] = typ; return; }
      liste_.push(typ ? [name, wert, typ] : [name, wert]);
    }
    var samml = {};  // Einfügereihenfolge und Kapazität je Set/Map (nicht in den Schritten gespeichert)
    function ordne(o) {
      var z = samml[o.id], e = javaOrdnung(z.ein, o.ordnung || 'hash', z.kap);
      if (o.map) o.map = e.map(function (x) { return [x.k, x.v]; }); else o.menge = e.map(function (x) { return x.k; });
      if ((o.ordnung || 'hash') === 'hash' && z.kap > 16) o.kap = z.kap;
    }
    function gleich(a, b) { return textVon(a) === textVon(b); }
    function station(o, i) { if (!o.band || !o.band[i]) throw new Error('ablauf: Band ' + o.id + ' hat keine Station ' + i); return o.band[i]; }
    function nimm(st, wert, o, i) {
      for (var j = 0; j < st.werte.length; j++) if (gleich(st.werte[j], wert)) return st.werte.splice(j, 1)[0];
      throw new Error('ablauf: ' + textVon(wert) + ' liegt nicht an Station ' + i + ' von Band ' + o.id);
    }
    function objekt(id) { for (var i = 0; i < st.objekte.length; i++) if (st.objekte[i].id === id) return st.objekte[i]; throw new Error('ablauf: Objekt ' + id + ' gibt es nicht'); }
    var a = {
      schritte: schritte,
      setze: function (name, wert, typ) { setzeIn(aktVars(), name, wert, typ); return a; },
      loesche: function (name) { var l = aktVars(); for (var i = 0; i < l.length; i++) if (l[i][0] === name) l.splice(i, 1); return a; },
      /* aufrufZeile: Zeile, die wartet (Standard: Zeile des letzten Schritts, wenn er in derselben Datei stand). */
      bereich: function (name, datei, aufrufZeile) {
        if (!st.bereiche) st.bereiche = [{ name: 'main', vars: st.vars }];
        var oben = st.bereiche[st.bereiche.length - 1];
        oben.datei = st.datei || (letzte && letzte.datei);
        if (aufrufZeile != null) oben.z = aufrufZeile;
        else if (letzte && letzte.datei === oben.datei) oben.z = letzte.z;
        else delete oben.z;
        st.bereiche.push({ name: name, vars: [] });
        if (datei) st.datei = datei;
        return a;
      },
      verlasse: function () {
        st.bereiche.pop();
        var oben = st.bereiche[st.bereiche.length - 1];
        if (oben.datei) st.datei = oben.datei;
        delete oben.z; delete oben.datei;
        return a;
      },
      datei: function (name) { st.datei = name; return a; },
      objekt: function (id, klasse, attr, opts) {
        var o = { id: String(id), klasse: klasse, attr: attr || [] };
        if (opts && opts.oben) o.oben = opts.oben;
        if (opts && opts.interfaces) o.interfaces = opts.interfaces;
        st.objekte.push(o); return a;
      },
      methode: function (id, klasse, name) { var o = objekt(String(id)); if (klasse) o.methode = { klasse: klasse, name: name }; else delete o.methode; return a; },
      menge: function (id, titel, opts) {
        var o = { id: String(id), titel: titel, menge: [] };
        if (opts && opts.ordnung) o.ordnung = opts.ordnung;
        samml[o.id] = { ein: [], kap: 16, nr: 0 }; st.objekte.push(o); return a;
      },
      map: function (id, titel, opts) {
        var o = { id: String(id), titel: titel, map: [] };
        if (opts && opts.ordnung) o.ordnung = opts.ordnung;
        samml[o.id] = { ein: [], kap: 16, nr: 0 }; st.objekte.push(o); return a;
      },
      /* pos (nur bei ordnung 'angegeben' oder 'sortiert' mit Objekten): an welcher Stelle das neue Element steht, ab 0 */
      hinzu: function (id, wert, pos) {
        var o = objekt(String(id)), z = samml[o.id];
        if (!o.menge || !z) throw new Error('ablauf: hinzu geht nur bei einer Menge (a.menge)');
        if (!z.ein.some(function (x) { return gleich(x.k, wert); })) {
          var neu = { k: wert, nr: z.nr++ };
          if (pos != null) z.ein.splice(pos, 0, neu); else z.ein.push(neu);
          if (z.ein.length > z.kap * 0.75) z.kap *= 2;
        }
        ordne(o); return a;
      },
      put: function (id, k, v, pos) {
        var o = objekt(String(id)), z = samml[o.id];
        if (!o.map || !z) throw new Error('ablauf: put geht nur bei einer Map (a.map)');
        var da = z.ein.filter(function (x) { return gleich(x.k, k); })[0];
        if (da) da.v = v;
        else { var neu = { k: k, v: v, nr: z.nr++ }; if (pos != null) z.ein.splice(pos, 0, neu); else z.ein.push(neu); if (z.ein.length > z.kap * 0.75) z.kap *= 2; }
        ordne(o); return a;
      },
      entferne: function (id, k) {
        var o = objekt(String(id)), z = samml[o.id];
        if (!z) throw new Error('ablauf: entferne geht nur bei Menge oder Map');
        z.ein = z.ein.filter(function (x) { return !gleich(x.k, k); });
        ordne(o); return a;
      },
      /* Text, den println für diese Menge, Map oder Schlange ausgibt, z. B. a.aus(a.alsText('S')) */
      alsText: function (id) { var t = sammlungText(objekt(String(id))); if (t == null) throw new Error('ablauf: alsText geht nur für Menge, Map oder Schlange mit einfachen Werten'); return t; },
      schlange: function (id, titel, werte) { st.objekte.push({ id: String(id), titel: titel, schlange: (werte || []).slice() }); return a; },
      hintenRein: function (id, w) { objekt(String(id)).schlange.push(w); return a; },
      vornRein: function (id, w) { objekt(String(id)).schlange.unshift(w); return a; },
      vornRaus: function (id) { var q = objekt(String(id)).schlange; if (!q.length) throw new Error('ablauf: Schlange ' + id + ' ist leer'); q.shift(); return a; },
      hintenRaus: function (id) { var q = objekt(String(id)).schlange; if (!q.length) throw new Error('ablauf: Schlange ' + id + ' ist leer'); q.pop(); return a; },
      band: function (id, titel, stationen, quelle) {
        st.objekte.push({ id: String(id), titel: titel, band: stationen.map(function (n, i) { return { name: n, werte: i === 0 ? (quelle || []).slice() : [] }; }) });
        return a;
      },
      schiebe: function (id, von, nach, wert, neuerWert) {
        var o = objekt(String(id)), w = nimm(station(o, von), wert, o, von);
        station(o, nach).werte.push(arguments.length > 4 ? neuerWert : w); return a;
      },
      /* Werte an einer Station ersetzen, z. B. das Ergebnis von count() oder anyMatch() an der letzten Station: a.station('B', 3, [true]) */
      station: function (id, i, werte) { station(objekt(String(id)), i).werte = werte.slice(); return a; },
      raus: function (id, i, wert) {
        var o = objekt(String(id)), st_ = station(o, i), w = nimm(st_, wert, o, i);
        (st_.raus = st_.raus || []).push(w); return a;
      },
      reihe: function (id, titel, werte) { st.objekte.push({ id: String(id), titel: titel, reihe: werte || [] }); return a; },
      attr: function (id, name, wert) { setzeIn(objekt(String(id)).attr, name, wert); return a; },
      fach: function (id, i, wert) { objekt(String(id)).reihe[i] = wert; return a; },
      /* Liste: add(i, x) und remove(i); die Fächer dahinter rücken nach. Der Zeiger eines Iterators rückt mit. */
      fuegeEin: function (id, i, wert) { var o = objekt(String(id)); o.reihe.splice(i, 0, wert); if (o.zeiger && o.zeiger.vor > i) o.zeiger.vor++; return a; },
      loescheFach: function (id, i) { var o = objekt(String(id)); o.reihe.splice(i, 1); if (o.zeiger && o.zeiger.vor > i) o.zeiger.vor--; return a; },
      /* Iterator-Zeiger zwischen den Fächern: vor = Nummer des Fachs, das next() als Nächstes liefert (0 … Länge). a.zeiger(id, null) entfernt ihn. */
      zeiger: function (id, name, vor) { var o = objekt(String(id)); if (name == null) delete o.zeiger; else o.zeiger = { name: name, vor: vor }; return a; },
      statisch: function (klasse, name, wert) {
        var k = st.statisch.filter(function (x) { return x.klasse === klasse; })[0];
        if (!k) { k = { klasse: klasse, attr: [] }; st.statisch.push(k); }
        setzeIn(k.attr, name, wert); return a;
      },
      aus: function (t) { st.aus.push(String(t)); return a; },
      ausRot: function (t) { st.aus.push({ rot: String(t) }); return a; },
      schritt: function (z, sagt, extra) {
        var s = { z: z, sagt: sagt };
        if (st.datei) s.datei = st.datei;
        if (st.bereiche) s.bereiche = kopie(st.bereiche); else s.vars = kopie(st.vars);
        if (st.objekte.length) s.objekte = kopie(st.objekte);
        if (st.statisch.length) s.statisch = kopie(st.statisch);
        if (st.aus.length) s.aus = kopie(st.aus);
        if (extra) for (var k in extra) { s[k] = extra[k]; if (k === 'datei') st.datei = extra[k]; }
        schritte.push(s); letzte = s;
        return a;
      }
    };
    return a;
  }

  /* Datenprüfung einer Karte (Objekt, Liste, Menge, Map, Schlange, Band). */
  var KARTEN_FELDER = ['id', 'klasse', 'titel', 'attr', 'reihe', 'oben', 'interfaces', 'methode', 'menge', 'map', 'schlange', 'band', 'ordnung', 'kap', 'zeiger'];
  function pruefeKarte(o, w) {
    var wo = w + 'Karte ' + o.id + ': ';
    Object.keys(o).forEach(function (k) { if (KARTEN_FELDER.indexOf(k) < 0) fehlerMelden(wo + 'unbekanntes Feld "' + k + '"'); });
    var kette = [o.klasse].concat(liste(o.oben));
    liste(o.attr).forEach(function (a) { if (a[2] && kette.indexOf(a[2]) < 0) fehlerMelden(wo + 'Attribut ' + a[0] + ' kommt aus ' + a[2] + ', das nicht in der Klassenkette steht'); });
    if (o.methode && kette.concat(liste(o.interfaces)).indexOf(o.methode.klasse) < 0) fehlerMelden(wo + 'Methode ' + o.methode.name + ' aus ' + o.methode.klasse + ', das weder in der Klassenkette noch bei interfaces steht');
    if (o.zeiger && (!o.reihe || o.zeiger.vor < 0 || o.zeiger.vor > o.reihe.length)) fehlerMelden(wo + 'Zeiger ' + o.zeiger.name + ' steht außerhalb der Reihe');
    if (o.ordnung && ['hash', 'sortiert', 'einfuegen', 'angegeben'].indexOf(o.ordnung) < 0) fehlerMelden(wo + 'unbekannte ordnung "' + o.ordnung + '"');
    if (o.menge || o.map) {
      var schl = o.map ? o.map.map(function (p) { return p[0]; }) : o.menge, ord = o.ordnung || 'hash';
      var texte = schl.map(textVon);
      texte.forEach(function (t, i) { if (texte.indexOf(t) !== i) fehlerMelden(wo + t + ' steht doppelt (in einer Menge/Map gibt es jeden Schlüssel nur einmal)'); });
      if (ord === 'hash') {
        var kap = o.kap || 16, vorher = -1;
        schl.forEach(function (x) {
          var f = fachNr(x, kap);
          if (f == null) fehlerMelden(wo + 'Reihenfolge von ' + textVon(x) + ' ist unbekannt (nur String, Integer, Character, Boolean; sonst ordnung: \'angegeben\')');
          else if (f < vorher) fehlerMelden(wo + 'Reihenfolge stimmt nicht mit Java überein: ' + textVon(x) + ' käme früher (Elemente mit a.hinzu/a.put eintragen, dann ordnet kurs.js selbst)');
          else vorher = f;
        });
      } else if (ord === 'sortiert' && !schl.some(istObjekt)) {
        schl.forEach(function (x, i) { if (i && vergleiche(schl[i - 1], x) > 0) fehlerMelden(wo + 'nicht sortiert bei ' + textVon(x)); });
      }
    }
    if (o.band) o.band.forEach(function (st, i) { if (!st.name) fehlerMelden(wo + 'Station ' + i + ' ohne Namen'); if (!Array.isArray(st.werte)) fehlerMelden(wo + 'Station ' + i + ' ohne werte'); });
  }

  function bauLauf(id, def) {
    var box = document.getElementById(id);
    if (!box) { fehlerMelden('Lauf ' + id + ': kein Element mit dieser id'); return; }
    box.classList.add('lauf');
    if (def.nebeneinander) box.classList.add('nebeneinander', 'breit');
    if (def.untereinander) box.classList.add('nebeneinander', 'untereinander');
    var ein = def.eingabe !== undefined ? def.eingabe : (def.label ? { art: 'zahl', label: def.label, start: def.start, proben: def.proben, min: def.min, max: def.max } : null);
    var pos = 0, schritte, dateien, gewaehlt = null;

    var eingabe = el('div', 'eingabe'), inp = null, chips = [];
    function wahlWert(w) { return w && typeof w === 'object' && 'wert' in w ? w.wert : w; }
    function wahlText(w) { return w && typeof w === 'object' && 'text' in w ? w.text : String(w); }
    if (ein && ein.art === 'zahl') {
      var lab = el('label', null, esc(ein.label) + ':'); lab.htmlFor = id + '-in';
      inp = document.createElement('input'); inp.type = 'number'; inp.id = id + '-in';
      if (ein.min != null) inp.min = ein.min;
      if (ein.max != null) inp.max = ein.max;
      eingabe.appendChild(lab); eingabe.appendChild(inp);
      liste(ein.proben).forEach(function (p) {
        var c = knopf('chip', esc(String(p)), function () { setze(p); });
        c.setAttribute('aria-label', ein.label + ' auf ' + p + ' setzen');
        eingabe.appendChild(c);
      });
      inp.onchange = function () { setze(inp.value); };
    } else if (ein && ein.art === 'wahl') {
      eingabe.appendChild(el('span', 'label', esc(ein.label) + ':'));
      ein.werte.forEach(function (w) {
        var c = knopf('chip', esc(wahlText(w)), function () { setze(wahlWert(w)); });
        c.setAttribute('aria-label', ein.label + ': ' + wahlText(w));
        c._wert = wahlWert(w); chips.push(c); eingabe.appendChild(c);
      });
    } else if (ein) fehlerMelden('Lauf ' + id + ': eingabe.art muss "zahl" oder "wahl" sein');

    var reiter = el('div', 'reiter'), dateiBox = el('div', 'dateien');
    var unten = el('div', 'unten'), links = el('div'), rechts = el('div');
    var speicher = el('div', 'speicher'), konsole = el('div', 'konsole');
    links.appendChild(el('h4', null, 'Im Speicher')); links.appendChild(speicher);
    rechts.appendChild(el('h4', null, 'Ausgabe')); rechts.appendChild(konsole);
    unten.appendChild(links); unten.appendChild(rechts);
    var sagt = el('div', 'sagt'); sagt.setAttribute('aria-live', 'polite');
    var knoepfe = el('div', 'knoepfe');
    var weiter = knopf('knopf haupt', 'Nächster Schritt'), zurueck = knopf('knopf', 'Zurück'), neu = knopf('knopf', 'Von vorn');
    var stand = el('span', 'stand');
    [weiter, zurueck, neu, stand].forEach(function (k) { knoepfe.appendChild(k); });
    box.innerHTML = '';
    if (ein) box.appendChild(eingabe);
    // Knöpfe über dem Code: beim Scrollen bleiben sie oben stehen (position: sticky), Code und Erklärung darunter.
    // Speicher, Ausgabe und Erklärung stehen in .seite: am Desktop rechts neben dem Code (kurs.css), sonst darunter.
    var seite = el('div', 'seite'); seite.appendChild(unten); seite.appendChild(sagt);
    [knoepfe, reiter, dateiBox, seite].forEach(function (k) { box.appendChild(k); });

    function dateiIndex(d, s) {
      if (d == null) return 0;
      if (dateien.length === 1 && !dateien[0].name) return 0;  // Lauf mit einer Datei ohne Namen: a.bereich(…, 'Main.java') meint sie

      for (var i = 0; i < dateien.length; i++) if (dateien[i].name === d) return i;
      fehlerMelden('Lauf ' + id + ', Schritt ' + (s + 1) + ': Datei "' + d + '" gibt es nicht');
      return 0;
    }
    function pruefeDaten(v) {
      var wo = 'Lauf ' + id + (ein ? ' (' + ein.label + ' ' + v + ')' : '');
      schritte.forEach(function (s, i) {
        var w = wo + ', Schritt ' + (i + 1) + ': ';
        Object.keys(s).forEach(function (k) { if (SCHRITT_FELDER.indexOf(k) < 0) fehlerMelden(w + 'unbekanntes Feld "' + k + '"'); });
        var d = dateien[dateiIndex(s.datei, i)], n = d.code.length, start = d.start || 1;
        if (typeof s.z !== 'number' || s.z < start || s.z >= start + n) fehlerMelden(w + 'Zeile ' + s.z + ' gibt es in ' + (d.name || 'dem Code') + ' nicht (Zeilen zählen ab 1)');
        if (!s.sagt) fehlerMelden(w + 'sagt fehlt');
        pruefeHtml(w + 'sagt', s.sagt);
        var ids = liste(s.objekte).map(function (o) { return String(o.id); });
        var m = flach(s);
        Object.keys(m).forEach(function (k) {
          String(m[k]).replace(/->([^,\]\[]+)/g, function (_, r) { if (ids.indexOf(r) < 0) fehlerMelden(w + k + ' zeigt auf Karte ' + r + ', die es nicht gibt'); });
        });
        liste(s.objekte).forEach(function (o) { pruefeKarte(o, w); });
        liste(s.aus).forEach(function (a) { if (typeof a !== 'string' && !(a && a.rot)) fehlerMelden(w + 'aus enthält etwas anderes als Text oder {rot}'); });
      });
      if (def.java) {  // nur für lauf-java.py: { dateien, main } ersetzt den Code des Laufs, { dazu } ergänzt versteckte Dateien
        var j = null;
        try { j = wertVon(def.java, v); } catch (e) { fehlerMelden(wo + ': java bricht ab: ' + e.message); }
        if (!j || typeof j !== 'object' || !(j.dateien || j.dazu)) fehlerMelden(wo + ': java braucht dateien oder dazu');
        else Object.keys(j).forEach(function (k) { if (['dateien', 'main', 'dazu'].indexOf(k) < 0) fehlerMelden(wo + ': java hat unbekanntes Feld "' + k + '"'); });
      }
    }
    /* Schlüssel für „wartet hier“: Bei einer einzigen Datei zählt der Dateiname nicht. */
    function wartKey(datei, z) { return (dateien.length === 1 ? '' : datei || '') + ':' + z; }
    function setze(v) {
      if (ein && ein.art === 'zahl') {
        v = Math.round(Number(v));
        if (isNaN(v)) v = ein.start;
        if (ein.min != null) v = Math.max(ein.min, v);
        if (ein.max != null) v = Math.min(ein.max, v);
        inp.value = v;
      }
      chips.forEach(function (c) { c.classList.toggle('an', c._wert === v); c.setAttribute('aria-pressed', c._wert === v ? 'true' : 'false'); });
      pos = 0; gewaehlt = null;
      try { schritte = def.schritte(v); } catch (e) { fehlerMelden('Lauf ' + id + ': schritte() bricht ab: ' + e.message); schritte = [{ z: 1, sagt: 'Fehler im Lauf' }]; }
      dateien = def.dateien ? wertVon(def.dateien, v) : [{ code: wertVon(def.code, v) }];
      if (!schritte || !schritte.length) { fehlerMelden('Lauf ' + id + ': keine Schritte'); schritte = [{ z: 1, sagt: 'Fehler im Lauf' }]; }
      dateiBox.innerHTML = ''; reiter.innerHTML = '';
      var bloecke = [];
      dateien.forEach(function (d, i) {
        var teil = el('div', 'datei');
        if (dateien.length > 1 || d.name) teil.appendChild(el('div', 'datei-name', esc(d.name || '')));
        var cb = codeBlock(d.code, { start: d.start }); bloecke.push(cb);
        teil.appendChild(cb); dateiBox.appendChild(teil);
        d._teil = teil; d._block = cb; d._kopf = teil.querySelector('.datei-name');
        if (dateien.length > 1) {
          d._reiter = knopf('chip', esc(d.name), function () { gewaehlt = i; zeigeDatei(); });
          reiter.appendChild(d._reiter);
        }
      });
      var lg = legende(bloecke, def.legende);
      if (lg) dateiBox.appendChild(lg);
      var gross = schritte.some(function (s) { return s.bereiche || s.objekte || s.statisch; });
      unten.classList.toggle('gross', gross || !!def.grosserSpeicher);
      pruefeDaten(v);
      zeige();
    }
    function zeigeDatei() {
      var di = gewaehlt != null ? gewaehlt : dateiIndex(schritte[pos].datei, pos);
      dateien.forEach(function (d, i) {
        d._teil.classList.toggle('sichtbar', i === di);
        if (d._reiter) { d._reiter.classList.toggle('an', i === di); d._reiter.setAttribute('aria-pressed', i === di ? 'true' : 'false'); }
      });
    }
    function zeige() {
      var s = schritte[pos], di = dateiIndex(s.datei, pos);
      var vorher = pos > 0 ? flach(schritte[pos - 1]) : {}, jetzt = flach(s);
      var neuAuto = Object.keys(jetzt).filter(function (k) { return vorher[k] !== jetzt[k]; });
      var wartet = {};
      liste(s.bereiche).forEach(function (b) { if (b.z != null) wartet[wartKey(b.datei, b.z)] = true; });
      dateien.forEach(function (d, i) {
        var skip = Array.isArray(s.skip) ? (i === di ? s.skip : []) : (s.skip && s.skip[d.name]) || [];
        var start = d.start || 1;
        d._block.querySelectorAll('.ln').forEach(function (ln, j) {
          var nr = start + j, hier = i === di && nr === s.z;
          ln.classList.toggle('cur', hier);
          ln.classList.toggle('wirft', hier && !!s.abbruch);
          ln.classList.toggle('skip', skip.indexOf(nr) >= 0 || (i === di && !!s.abbruch && nr > s.z));
          ln.classList.toggle('wartet', !hier && !!wartet[wartKey(d.name, nr)]);
          if (hier && s.teil) ln.setAttribute('data-teil', s.teil); else ln.removeAttribute('data-teil');
        });
        if (d._kopf) d._kopf.classList.toggle('aktiv', dateien.length > 1 && i === di);
      });
      gewaehlt = null; zeigeDatei();
      zeichneSpeicher(s, s.neu != null ? null : neuAuto);
      var aus = liste(s.aus);
      if (aus.length) {
        konsole.className = 'konsole';
        konsole.innerHTML = aus.map(function (a) { return typeof a === 'object' ? '<span class="rot">' + esc(a.rot) + '</span>' : esc(a); }).join('\n');
      } else { konsole.className = 'konsole leer'; konsole.textContent = 'noch nichts'; }
      sagt.innerHTML = '<p>' + s.sagt + '</p>';
      pfeileZusammen(sagt);
      stand.textContent = 'Schritt ' + (pos + 1) + ' von ' + schritte.length;
      zurueck.disabled = pos === 0;
      weiter.disabled = pos === schritte.length - 1;
    }
    function zeichneSpeicher(s, neuAuto) {
      /* „neu“ von Hand: Namen wie 'points', '1.age', 'Dog.count', 'names[2]'. Sonst automatisch: alles, was sich geändert hat. */
      var handNeu = liste(s.neu);
      function istNeu(schluessel, kurz) { return neuAuto ? neuAuto.indexOf(schluessel) >= 0 : handNeu.indexOf(kurz) >= 0; }
      function zellen(schluessel, kurz) {
        var r = [];
        if (neuAuto) neuAuto.forEach(function (k) { var m = /^(.+)\[(\d+)\]$/.exec(k); if (m && m[1] === schluessel) r.push(Number(m[2])); });
        else handNeu.forEach(function (n) { var m = /^(.+)\[(\d+)\]$/.exec(n); if (m && m[1] === kurz) r.push(Number(m[2])); });
        return r;
      }
      function varKarte(bi, v) {
        var key = bi + '/' + v[0], z = zeigeWert(v[1], zellen(key, v[0]));
        var d = el('div', 'var' + (z.leer ? ' leer' : '') + (istNeu(key, v[0]) ? ' neu' : ''));
        d.appendChild(el('span', 'name', esc(v[0])));
        if (v[2]) d.appendChild(el('span', 'vtyp', farbe('«typ:' + v[2] + '»')));  // statischer Typ der Variable
        d.appendChild(el(z.reihe ? 'div' : 'span', 'wert', z.html));
        return d;
      }
      function attrZeile(key, a) {
        var ak = key + '.' + a[0], z2 = zeigeWert(a[1], zellen(ak, ak));
        return el('div', 'attr' + (istNeu(ak, ak) ? ' neu' : ''), '<span class="an">' + esc(a[0]) + '</span><span class="aw">' + z2.html + '</span>');
      }
      /* Reihe ohne Fachnummern (Set, Queue, Band); neu = Schlüssel aus flach(), die neu sind */
      function faecherOhneNr(werte, neuSchluessel, klasse) {
        var html = '<span class="faecher ' + (klasse || '') + '">';
        if (!werte.length) html += '<span class="leer-liste">leer</span>';
        werte.forEach(function (x, i) { html += '<span' + (neuSchluessel && neuSchluessel(x, i) ? ' class="neu"' : '') + '>' + zeigeWert(x).html + '</span>'; });
        return html + '</span>';
      }
      function karte(o, istKlasse) {
        var key = istKlasse ? o.klasse : String(o.id);
        var art = o.menge ? ' menge' : o.map ? ' map-karte' : o.schlange ? ' schlange' : o.band ? ' band' : '';
        var k = el('div', 'karte' + art + (istKlasse ? ' klasse' : '') + (!istKlasse && istNeu('#' + key, key) ? ' neu' : ''));
        var kopf = istKlasse ? esc(o.klasse) + ' <small>gehört der Klasse</small>' : '<span class="marke">' + esc(o.id) + '</span>' + esc(o.klasse || o.titel || '');
        var auch = liste(o.oben).concat(liste(o.interfaces));
        if (auch.length) kopf += '<small class="kette">ist auch ein ' + auch.map(esc).join(', ') + '</small>';
        k.appendChild(el('div', 'kopf-k', kopf));
        if (o.methode) k.appendChild(el('div', 'methode-aus', 'läuft: <code>' + esc(o.methode.name) + '</code> aus <b>' + esc(o.methode.klasse) + '</b>'));
        if (o.reihe) {
          var z = zeigeWert({ array: o.reihe }, zellen(key, key));
          var vr = el('div', 'var-reihe', z.html);
          if (o.zeiger) {  // Iterator-Zeiger zwischen zwei Fächern
            var fa = vr.querySelector('.faecher'), mk = el('span', 'iter-zeiger', esc(o.zeiger.name));
            var leer = fa.querySelector('.leer-liste');
            fa.insertBefore(mk, leer ? null : fa.children[o.zeiger.vor] || null);
          }
          k.appendChild(vr);
        }
        if (o.menge) k.appendChild(el('div', 'var-reihe', faecherOhneNr(o.menge, function (x) { return istNeu(key + '∋' + textVon(x), key + '∋' + textVon(x)); })));
        if (o.schlange) {
          var n = {};
          k.appendChild(el('div', 'var-reihe', faecherOhneNr(o.schlange, function (x) { var t = textVon(x); n[t] = (n[t] || 0) + 1; var sk = key + '∋' + t + '#' + n[t]; return istNeu(sk, sk); }, 'vorn-hinten')));
        }
        if (o.map) {
          if (!o.map.length) k.appendChild(el('div', 'attr leer-map', '<span class="an">leer</span><span class="aw"></span>'));
          o.map.forEach(function (p) {
            var mk = key + '[' + textVon(p[0]) + ']';
            k.appendChild(el('div', 'attr' + (istNeu(mk, mk) ? ' neu' : ''), '<span class="an">' + zeigeWert(p[0]).html + '</span><span class="aw">' + zeigeWert(p[1]).html + '</span>'));
          });
        }
        if (o.band) {
          var reihe = el('div', 'stationen');
          o.band.forEach(function (st, i) {
            var sk = key + '@' + i;
            var werte = liste(st.werte).concat(liste(st.raus).map(function (x) { return { _raus: x }; }));
            var html = '<span class="faecher">' + (werte.length ? '' : '<span class="leer-liste">leer</span>') + werte.map(function (x) {
              return x && x._raus !== undefined ? '<span class="raus">✗ ' + zeigeWert(x._raus).html + '</span>' : '<span>' + zeigeWert(x).html + '</span>';
            }).join('') + '</span>';
            reihe.appendChild(el('div', 'attr station' + (i === 0 ? ' quelle' : i === o.band.length - 1 ? ' ende' : '') + (istNeu(sk, sk) ? ' neu' : ''),
              '<span class="an">' + farbe(st.name) + '</span><span class="aw">' + html + '</span>'));
          });
          k.appendChild(reihe);
        }
        /* Attribute, nach deklarierender Klasse gruppiert (Oberklasse zuerst), wenn eine Klassenkette angegeben ist */
        var kette = o.oben && o.oben.length ? o.oben.slice().reverse().concat([o.klasse]) : null;
        if (kette) {
          kette.forEach(function (kl) {
            var eigene = liste(o.attr).filter(function (a) { return (a[2] || o.klasse) === kl; });
            var ab = el('div', 'abschnitt' + (o.methode && o.methode.klasse === kl ? ' aktiv' : ''), 'aus ' + esc(kl));
            k.appendChild(ab);
            eigene.forEach(function (a) { k.appendChild(attrZeile(key, a)); });
          });
        } else liste(o.attr).forEach(function (a) { k.appendChild(attrZeile(key, a)); });
        return k;
      }
      speicher.innerHTML = '';
      if (s.bereiche) {
        var teil = el('div', 'speicher-teil'), reihe = el('div', 'speicher');
        teil.appendChild(el('h5', null, 'Variablen (ein Bereich je Methode, die gerade läuft oder wartet)'));
        var laeuft = s.laeuft != null ? s.laeuft : s.bereiche.length - 1;
        s.bereiche.forEach(function (b, i) {
          var bd = el('div', 'bereich' + (i === laeuft ? ' laeuft' : '') + (liste(b.vars).length ? '' : ' leer'));
          bd.appendChild(el('div', 'titel', esc(b.name) + (i !== laeuft && b.z != null ? ' · wartet in Zeile ' + b.z : '')));
          var vs = el('div', 'vars');
          liste(b.vars).forEach(function (v) { vs.appendChild(varKarte(i, v)); });
          bd.appendChild(vs);
          reihe.appendChild(bd);
        });
        if (s.gibt != null) reihe.appendChild(el('div', 'rueckgabe', 'gibt zurück: ' + zeigeWert(s.gibt).html));
        teil.appendChild(reihe); speicher.appendChild(teil);
      } else {
        liste(s.vars).forEach(function (v) { speicher.appendChild(varKarte(0, v)); });
        if (s.gibt != null) speicher.appendChild(el('div', 'rueckgabe', 'gibt zurück: ' + zeigeWert(s.gibt).html));
      }
      if (s.objekte && s.objekte.length) {
        var ot = el('div', 'speicher-teil');
        ot.appendChild(el('h5', null, 'Objekte'));
        var karten = el('div', 'karten');
        s.objekte.forEach(function (o) { karten.appendChild(karte(o, false)); });
        ot.appendChild(karten); speicher.appendChild(ot);
      }
      if (s.statisch && s.statisch.length) {
        var kt = el('div', 'speicher-teil');
        kt.appendChild(el('h5', null, 'static: gehört der Klasse, gibt es nur einmal'));
        var kk = el('div', 'karten');
        s.statisch.forEach(function (o) { kk.appendChild(karte(o, true)); });
        kt.appendChild(kk); speicher.appendChild(kt);
      }
    }
    weiter.onclick = function () { if (pos < schritte.length - 1) { pos++; zeige(); } };
    zurueck.onclick = function () { if (pos > 0) { pos--; zeige(); } };
    neu.onclick = function () { pos = 0; zeige(); };
    setze(ein ? (ein.art === 'wahl' && ein.start === undefined ? wahlWert(ein.werte[0]) : ein.start) : null);

    laeufe.push({
      id: id, box: box, setze: setze,
      proben: ein ? (ein.art === 'wahl' ? ein.werte.map(wahlWert) : liste(ein.proben)) : [null],
      schritteFuer: function (v) { try { return def.schritte(v); } catch (e) { return [{ z: 1, sagt: 'Fehler im Lauf' }]; } },  // Fehler ist schon als DATENFEHLER gemeldet
      dateienFuer: function (v) { return def.dateien ? wertVon(def.dateien, v) : [{ code: wertVon(def.code, v) }]; },
      java: def.java ? function (v) { return wertVon(def.java, v); } : null
    });
  }

  /* ---------- Fragen ---------- */

  /* Feste, aber unregelmäßige Reihenfolge (jedes Mal gleich, nie schon richtig). */
  function mischen(n, saat) {
    var o = [], x = saat || 7, i, j, t;
    for (i = 0; i < n; i++) o.push(i);
    for (i = n - 1; i > 0; i--) { x = (x * 1103515245 + 12345) % 2147483648; j = x % (i + 1); t = o[i]; o[i] = o[j]; o[j] = t; }
    if (o.every(function (v, k) { return v === k; }) && n > 1) { t = o[0]; o[0] = o[1]; o[1] = t; }
    return o;
  }

  var fragen = [];
  function bauFragen(liste_, ziel) {
    var fragenBox = document.getElementById(ziel || 'fragen');
    if (!fragenBox) { if (liste_.length) fehlerMelden('Fragen: kein Element mit id="fragen"'); return; }
    liste_.forEach(function (f, n) {
      var wo = 'Frage ' + (n + 1) + ': ';
      ['frage', 'text', 'richtig', 'falsch'].forEach(function (k) { pruefeHtml(wo + k, f[k]); });
      liste(f.optionen).forEach(function (o, j) { pruefeText(wo + 'Antwort ' + (j + 1) + ' (t)', o.t); pruefeHtml(wo + 'Antwort ' + (j + 1) + ' (warum)', o.warum); });
      if (f.warum && typeof f.warum === 'object') Object.keys(f.warum).forEach(function (z) { pruefeHtml(wo + 'warum[' + z + ']', f.warum[z]); });
      if (f.falschBei) Object.keys(f.falschBei).forEach(function (k) { pruefeHtml(wo + 'falschBei[' + k + ']', f.falschBei[k]); });
      liste(f.paare).forEach(function (p, j) { if (f.linksCode !== false) pruefeText(wo + 'Paar ' + (j + 1) + ' links', p[0]); pruefeText(wo + 'Paar ' + (j + 1) + ' rechts', p[1]); pruefeHtml(wo + 'Paar ' + (j + 1) + ' warumFalsch', p[2]); });
      var box = el('div', 'frage');
      box.appendChild(el('h3', null, (n + 1) + '. ' + f.frage));
      if (f.text) box.appendChild(el('div', null, f.text));
      var rueck = el('div', 'rueck'); rueck.setAttribute('aria-live', 'polite');
      function melde(gut, text) { rueck.className = 'rueck ' + (gut ? 'richtig' : 'falsch'); rueck.innerHTML = text; pfeileZusammen(rueck); }
      var api = { art: f.art, box: box, rueck: rueck, f: f };

      if (f.art === 'wahl') {
        if (f.code) box.appendChild(codeBlock(f.code));
        var reihe = el('div', 'antworten');
        if (!f.optionen.some(function (o) { return o.ok; })) fehlerMelden('Frage ' + (n + 1) + ': keine Antwort mit ok: true');
        f.optionen.forEach(function (o) {
          var b = knopf('antwort' + (f.code || f.mono ? '' : ' text'), esc(o.t), function () {
            reihe.querySelectorAll('.antwort').forEach(function (x) { x.classList.remove('richtig', 'falsch'); });
            b.classList.add(o.ok ? 'richtig' : 'falsch');
            melde(!!o.ok, o.warum);
          });
          reihe.appendChild(b);
        });
        box.appendChild(reihe);
      } else if (f.art === 'zeile') {
        var oks = liste(f.ok);
        var cb = codeBlock(f.code, { klasse: 'waehlbar', start: f.start });
        var start = f.start || 1;
        cb.querySelectorAll('.ln').forEach(function (ln, i) {
          var nr = start + i, gut = oks.indexOf(nr) >= 0;
          ln.tabIndex = 0; ln.setAttribute('role', 'button'); ln.setAttribute('aria-label', 'Zeile ' + nr + ' wählen');
          function wahl() {
            cb.querySelectorAll('.ln').forEach(function (x) { x.classList.remove('richtig', 'falsch'); });
            ln.classList.add(gut ? 'richtig' : 'falsch');
            var extra = f.warum && f.warum[nr];
            melde(gut, extra || (gut ? f.richtig : f.falsch));
          }
          ln.onclick = wahl;
          ln.onkeydown = function (e) { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); wahl(); } };
        });
        box.appendChild(cb);
      } else if (f.art === 'luecke') {
        var zeilen = f.code || [f.vor + '___' + f.nach];
        var antworten = zeilen.join('\n').split('___').length - 1;
        var oksL = antworten > 1 ? f.ok : [f.ok];
        var cbl = codeBlock(zeilen.map(function (z) { return z.replace(/___/g, '\u0001'); }));
        var inputs = [], nrL = 0;
        cbl.querySelectorAll('.txt').forEach(function (t) {
          t.innerHTML = t.innerHTML.replace(/\u0001/g, function () {
            var breite = Math.max.apply(null, liste(oksL[nrL]).map(function (o) { return o.length; }).concat([2]));
            nrL++;
            return '<input class="luecke" style="width:' + (breite * 0.62 + 2.6) + 'em" aria-label="Lücke ' + nrL + '" maxlength="' + (breite + 12) + '">';
          });
        });
        cbl.querySelectorAll('input').forEach(function (i) { inputs.push(i); });
        box.appendChild(cbl);
        var norm = function (s) { return f.exakt ? s.trim() : s.replace(/\s+/g, ''); };
        var check = function () {
          var gut = inputs.every(function (inp, i) { return liste(oksL[i]).map(norm).indexOf(norm(inp.value)) >= 0; });
          var extra = !gut && f.falschBei && inputs.length === 1 && f.falschBei[norm(inputs[0].value)];
          melde(gut, gut ? f.richtig : (extra || f.falsch));
        };
        inputs.forEach(function (inp) { inp.onkeydown = function (e) { if (e.key === 'Enter') check(); }; });
        var r = el('div', 'antworten'); r.appendChild(knopf('knopf haupt', 'Prüfen', check)); box.appendChild(r);
        api.inputs = inputs; api.oks = oksL;
      } else if (f.art === 'reihenfolge') {
        var n0 = f.zeilen.length;
        var ord = f.start ? f.start.map(function (x) { return x - 1; }) : mischen(n0, f.zeilen.join('').length);
        var ul = el('ol', 'reihe-liste');
        var zeichne = function (markieren) {
          ul.innerHTML = '';
          ord.forEach(function (zi, platz) {
            var li = el('li', 'reihe-zeile');
            if (markieren) li.classList.add(passt(platz) ? 'richtig' : 'falsch');
            li.appendChild(el('span', 'txt', farbe(f.zeilen[zi])));
            var hoch = knopf('', '↑', function () { tausche(platz, platz - 1); });
            var runter = knopf('', '↓', function () { tausche(platz, platz + 1); });
            hoch.setAttribute('aria-label', 'Zeile ' + (platz + 1) + ' nach oben'); runter.setAttribute('aria-label', 'Zeile ' + (platz + 1) + ' nach unten');
            hoch.disabled = platz === 0; runter.disabled = platz === ord.length - 1;
            li.appendChild(hoch); li.appendChild(runter);
            ul.appendChild(li);
          });
        };
        var passt = function (platz) { return rein(f.zeilen[ord[platz]]) === rein(f.zeilen[platz]); };
        var tausche = function (a, b) {
          if (b < 0 || b >= ord.length) return;
          var t = ord[a]; ord[a] = ord[b]; ord[b] = t;
          zeichne(false); rueck.className = 'rueck'; rueck.innerHTML = '';
          var ziel = ul.children[b].querySelectorAll('button')[b < a ? 0 : 1];
          if (ziel && !ziel.disabled) ziel.focus(); else ul.children[b].querySelector('button:not([disabled])').focus();
        };
        zeichne(false);
        box.appendChild(ul);
        var pruefeR = function () {
          var gut = ord.every(function (_, p) { return passt(p); });
          zeichne(true);
          melde(gut, gut ? (f.richtig || 'Richtig. Alle Zeilen stehen am richtigen Platz.') : (f.falsch || 'Die rot markierten Zeilen stehen noch am falschen Platz.'));
        };
        var rr = el('div', 'antworten'); rr.appendChild(knopf('knopf haupt', 'Prüfen', pruefeR)); box.appendChild(rr);
        api.setzeOrdnung = function (o) { ord = o.slice(); zeichne(false); };
        api.ordnung = function () { return ord.slice(); };
        api.pruefe = pruefeR;
      } else if (f.art === 'zuordnen') {
        var optionen = f.optionen || f.paare.map(function (p) { return p[1]; }).slice().sort(function (a, b) { return rein(a).localeCompare(rein(b), 'de'); });
        var tab = el('table', 'zuordnung'), selects = [];
        f.paare.forEach(function (p, i) {
          var tr = el('tr');
          tr.appendChild(el('td', null, f.linksCode === false ? p[0] : esc(p[0])));
          var td = el('td'), sel = document.createElement('select');
          sel.setAttribute('aria-label', 'Bedeutung für ' + rein(p[0]));
          sel.appendChild(new Option('bitte wählen', ''));
          optionen.forEach(function (o) { sel.appendChild(new Option(o, o)); });
          td.appendChild(sel); tr.appendChild(td); tab.appendChild(tr); selects.push(sel);
        });
        box.appendChild(el('div', 'tabelle-rahmen')).appendChild(tab);
        var pruefeZ = function () {
          var falsch = [];
          f.paare.forEach(function (p, i) {
            var gut = selects[i].value === p[1];
            tab.rows[i].className = gut ? 'richtig' : 'falsch';
            if (!gut) falsch.push(p[2] ? '<li><code>' + esc(p[0]) + '</code>: ' + p[2] + '</li>' : '');
          });
          var gut = !falsch.length;
          melde(gut, gut ? f.richtig : (f.falsch || 'Noch nicht ganz.') + (falsch.join('') ? '<ul>' + falsch.join('') + '</ul>' : ''));
        };
        var rz = el('div', 'antworten'); rz.appendChild(knopf('knopf haupt', 'Prüfen', pruefeZ)); box.appendChild(rz);
        api.selects = selects; api.pruefe = pruefeZ;
      } else {
        fehlerMelden('Frage ' + (n + 1) + ': unbekannte Art ' + f.art);
      }
      box.appendChild(rueck);
      fragenBox.appendChild(box);
      fragen.push(api);
    });
  }

  /* ---------- Typische Fehler als Daten ----------
     fehler: [{ titel, code: [Zeilen], start, rot: [Zeilen], meldung: 'echter Wortlaut', quelle: 'VS Code' | 'Terminal' | 'Test' | 'Programm' | 'Ausgabe',
                text: 'HTML: was das heißt und wie du es behebst' }]   (quelle fehlt oder meldung fehlt: kein roter Fehlertext) */
  /* meldung mit \n (z. B. Stacktrace mit „at“-Zeilen) erscheint mehrzeilig, als eigener Block; \t rückt ein wie im Terminal. */
  var QUELLE = { 'Warnung': 'VS Code warnt (gelb unterstrichen):', 'VS Code': 'VS Code meldet:', 'Terminal': 'Im Terminal steht:', 'Test': 'Der Test meldet:', 'Programm': 'Das Programm bricht ab mit:', 'Ausgabe': 'Das Programm gibt aus:' };
  function bauFehler(liste_) {
    var ziel = document.getElementById('fehler');
    if (!ziel) { if (liste_.length) fehlerMelden('Fehler: kein Element mit id="fehler"'); return; }
    liste_.forEach(function (f, i) {
      var wo = 'Fehler ' + (i + 1) + ': ';
      pruefeHtml(wo + 'titel', f.titel); pruefeHtml(wo + 'text', f.text); pruefeText(wo + 'meldung', f.meldung);
      var box = el('div', 'fehler');
      box.appendChild(el('h3', null, f.titel));
      if (f.code) {
        var cb = codeBlock(f.code, { start: f.start });
        liste(f.rot).forEach(function (z) { var ln = cb.querySelectorAll('.ln')[z - (f.start || 1)]; if (ln) ln.classList.add('wirft'); else fehlerMelden('Fehler ' + (i + 1) + ': rote Zeile ' + z + ' gibt es nicht'); });
        box.appendChild(cb);
      }
      if (f.meldung) {
        if (!QUELLE[f.quelle || 'VS Code']) fehlerMelden('Fehler ' + (i + 1) + ': unbekannte quelle ' + f.quelle);
        var mehrzeilig = String(f.meldung).indexOf('\n') >= 0;
        box.appendChild(el('p', null, (QUELLE[f.quelle || 'VS Code'] || '') + ' <span class="meldung' + (f.quelle === 'Warnung' ? ' warnung' : '') + (mehrzeilig ? ' mehrzeilig' : '') + '">' + esc(f.meldung) + '</span>'));
      }
      if (f.text) box.appendChild(el('div', 'fehler-text', f.text));
      ziel.appendChild(box);
    });
  }

  /* ---------- Aufgaben im Projekt ---------- */

  var aufgabenListe = [], kapitelNr = null;
  function bauAufgaben(liste_) {
    var aufgabenBox = document.getElementById('aufgaben');
    if (!aufgabenBox) { if (liste_.length) fehlerMelden('Aufgaben: kein Element mit id="aufgaben"'); return; }
    var fortschritt = document.getElementById('fortschritt');
    if (!fortschritt) { fortschritt = el('p', 'fortschritt'); fortschritt.id = 'fortschritt'; aufgabenBox.parentNode.insertBefore(fortschritt, aufgabenBox.nextSibling); }
    var naechstes = nachbarn(kapitelNr).weiter;
    function zaehle() {
      var n = aufgabenBox.querySelectorAll('input[type=checkbox]:checked').length;
      fortschritt.textContent = n === liste_.length
        ? (liste_.length === 1 ? 'Aufgabe geschafft.' : 'Alle ' + zahlwort(liste_.length) + ' Aufgaben geschafft.') + (naechstes ? ' Weiter mit Kapitel ' + naechstes.nr + '.' : '')
        : n + ' von ' + liste_.length + ' Aufgaben geschafft.';
    }
    liste_.forEach(function (a, i) {
      var wo = 'Aufgabe ' + (i + 1) + ': ';
      pruefeHtml(wo + 'titel', a.titel); pruefeHtml(wo + 'text', a.text); pruefeHtml(wo + 'erklaerung', a.erklaerung); pruefeText(wo + 'datei', a.datei);
      liste(a.tipps).forEach(function (t, j) { pruefeHtml(wo + 'Tipp ' + (j + 1), t); });
      var kap = KAPITEL.filter(function (k) { return k.nr === kapitelNr; })[0];
      var id = a.id || ((kap ? kap.merkname : 'k' + zwei(kapitelNr)) + '-' + (i + 1));
      var box = el('div', 'aufgabe');
      box.appendChild(el('h3', null, a.titel));
      if (a.datei) box.appendChild(el('div', 'datei', esc(a.datei)));
      box.appendChild(el('div', null, a.text));
      if (a.befehl) box.appendChild(el('p', null, 'Test im Terminal: <code>' + esc(a.befehl) + '</code>'));
      liste(a.tipps).forEach(function (t, j) {
        var d = el('details'); d.appendChild(el('summary', null, 'Tipp ' + (j + 1))); d.appendChild(el('p', null, t)); box.appendChild(d);
      });
      var d = el('details'); d.appendChild(el('summary', null, 'Lösung zeigen (erst nach einem eigenen Versuch)'));
      var teile = typeof a.loesung[0] === 'string' ? [{ code: a.loesung }] : a.loesung;
      teile.forEach(function (t) {
        if (t.datei) d.appendChild(el('div', 'datei-name', esc(t.datei)));
        d.appendChild(codeBlock(t.code, { start: t.start }));
      });
      if (a.erklaerung) d.appendChild(el('div', null, a.erklaerung));
      box.appendChild(d);
      var lab = el('label', 'geschafft'), cb = document.createElement('input'); cb.type = 'checkbox';
      cb.checked = holen('crashkurs-' + id) === '1';
      cb.onchange = function () { merken('crashkurs-' + id, cb.checked ? '1' : '0'); zaehle(); };
      lab.appendChild(cb); lab.appendChild(document.createTextNode('Mein Test ist grün'));
      box.appendChild(lab);
      aufgabenBox.appendChild(box);
      aufgabenListe.push(id);
    });
    zaehle();
  }

  /* ---------- Navigation ---------- */

  function nachbarn(nr) {
    var sicht = KAPITEL.filter(function (k) { return sichtbar(k, nr); }), r = { zurueck: null, weiter: null };
    sicht.forEach(function (k, i) { if (k.nr === nr) { r.zurueck = sicht[i - 1] || null; r.weiter = sicht[i + 1] || null; } });
    return r;
  }
  function geschafft(k) {
    var n = 0;
    for (var i = 1; i <= k.aufgaben; i++) if (holen('crashkurs-' + k.merkname + '-' + i) === '1') n++;
    return n;
  }
  function kapitelListe(hier, mitStand) {
    var wrap = el('div', 'teile');
    TEILE.forEach(function (t) {
      var ks = KAPITEL.filter(function (k) { return k.teil === t.id && sichtbar(k, hier); });
      if (!ks.length) return;
      wrap.appendChild(el('h3', null, 'Teil ' + t.id + ': ' + esc(t.titel)));
      var ol = el('ol', 'kapitel');
      ks.forEach(function (k) {
        var li = el('li', k.nr === hier ? 'hier' : '');
        if (k.nr === hier) li.setAttribute('aria-current', 'page');
        var html = '<span class="nr">' + k.nr + '</span><span><a href="' + k.datei + '">' + esc(k.titel) + '</a>';
        if (mitStand) {
          var g = geschafft(k);
          html += '<small>' + (g === k.aufgaben ? 'alle Aufgaben geschafft' : g + ' von ' + k.aufgaben + ' Aufgaben geschafft') + '</small>';
          if (g === k.aufgaben) li.classList.add('fertig');
        }
        li.innerHTML = html + '</span>';
        ol.appendChild(li);
      });
      wrap.appendChild(ol);
    });
    return wrap;
  }
  function bauNavigation(nr) {
    var main = document.querySelector('main.kurs');
    var k = KAPITEL.filter(function (x) { return x.nr === nr; })[0];
    if (!k) return;
    var teil = TEILE.filter(function (t) { return t.id === k.teil; })[0];
    var kopf = el('nav', 'kopf'); kopf.setAttribute('aria-label', 'Kursnavigation');
    // „Kapitel n von N“: N zählt nur sichtbare Kapitel (mit ?alle: alle). Als N gilt die höchste sichtbare Nummer,
    // damit die Angabe auch stimmt, wenn ein späteres Kapitel vor einem früheren freigeschaltet wird.
    var bis = KAPITEL.filter(function (x) { return sichtbar(x, nr); }).reduce(function (m, x) { return Math.max(m, x.nr); }, 0);
    kopf.innerHTML = '<a href="index.html">Java-Crashkurs</a><span class="wo">Kapitel ' + nr + ' von ' + bis + '</span><span>Teil ' + k.teil + ': ' + esc(teil.titel) + '</span>';
    var alle = el('details', 'alle');
    alle.appendChild(el('summary', null, 'Alle Kapitel'));
    alle.appendChild(kapitelListe(nr, false));
    main.insertBefore(alle, main.firstChild);
    main.insertBefore(kopf, alle);
    if (!main.querySelector('h1')) main.insertBefore(el('h1', null, esc(k.titel)), alle.nextSibling);
    var nb = nachbarn(nr), unten = el('nav', 'blaettern'); unten.setAttribute('aria-label', 'Vor und zurück');
    if (nb.zurueck) unten.appendChild(el('a', 'zurueck', '<small>← Kapitel ' + nb.zurueck.nr + '</small>' + esc(nb.zurueck.titel))).href = nb.zurueck.datei;
    else unten.appendChild(el('a', 'zurueck', '<small>← Start</small>Übersicht')).href = 'index.html';
    if (nb.weiter) unten.appendChild(el('a', 'vor', '<small>Kapitel ' + nb.weiter.nr + ' →</small>' + esc(nb.weiter.titel))).href = nb.weiter.datei;
    else unten.appendChild(el('a', 'vor', '<small>Zurück zum Start →</small>Übersicht')).href = 'index.html';
    main.appendChild(unten);
    if (!/–|Java-Crashkurs/.test(document.title)) document.title = 'Kapitel ' + nr + ': ' + k.titel + ' – Java-Crashkurs';
  }

  /* ---------- Javadoc-Auszug ----------
     javadoc: { id: { kopf: 'public char charAt(int index)', text: 'Returns the char value at the specified index.',
                      param: [['index', 'the index of the char value']], rueckgabe: 'the char value …',
                      wirft: [['IndexOutOfBoundsException', 'if the index argument is negative …']], siehe: ['String#length()'],
                      autor, version, seit, veraltet, kommentar: true | false, titel,
                      uebersetzung: [['erster Satz', 'Liefert das Zeichen …'], ['Parameters', '…'], ['Returns', '…']] } }
     in <div class="javadoc" id="…"></div>. kommentar: true zeigt zusätzlich den Javadoc-Kommentar im Code, aus dem die Ansicht entsteht.
     Texte sind HTML. In der Codeansicht (kommentar: true) wird <code>x</code> zu {@code x}, andere Tags fallen weg, &lt; wird <.
     uebersetzung: deutsche Übersetzung als Tabelle „Teil / heißt“ unter der Ansicht (wie in Kapitel 15), Zeilen [Teil, Text als HTML].
     kopf darf «farbe:…»-Markierungen enthalten. Datenprüfung: jeder Parameter im Kopf hat @param und umgekehrt,
     @return genau dann, wenn der Rückgabetyp nicht void ist (Konstruktoren ohne). */
  var JAVADOC_FELDER = ['kopf', 'text', 'param', 'rueckgabe', 'wirft', 'siehe', 'autor', 'version', 'seit', 'veraltet', 'kommentar', 'titel', 'uebersetzung'];
  var javadocs = [];
  function kopfTeile(kopf) {
    var r = rein(kopf), m = /^\s*((?:(?:public|private|protected|static|final|abstract|default)\s+)*)(?:(<[^>]+>)\s+)?(?:([\w<>\[\], ?.]+?)\s+)?(\w+)\s*\(([^)]*)\)/.exec(r);
    if (!m) return null;
    var params = [], tiefe = 0, akt = '';
    (m[5] + ',').split('').forEach(function (c) {
      if (c === '<') tiefe++; if (c === '>') tiefe--;
      if (c === ',' && tiefe === 0) { if (akt.trim()) params.push(akt.trim().split(/\s+/).pop()); akt = ''; } else akt += c;
    });
    return { typ: m[3] || null, name: m[4], params: params };
  }
  function ausHtml(t) { return String(t).replace(/<code>(.*?)<\/code>/g, '{@code $1}').replace(/<[^>]+>/g, '').replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&amp;/g, '&'); }
  function bauJavadoc(id, d) {
    var box = document.getElementById(id);
    if (!box) { fehlerMelden('Javadoc ' + id + ': kein Element mit dieser id'); return; }
    Object.keys(d).forEach(function (k) { if (JAVADOC_FELDER.indexOf(k) < 0) fehlerMelden('Javadoc ' + id + ': unbekanntes Feld "' + k + '"'); });
    ['text', 'rueckgabe', 'veraltet'].forEach(function (k) { pruefeHtml('Javadoc ' + id + ': ' + k, d[k]); });
    liste(d.param).concat(liste(d.wirft)).forEach(function (p) { pruefeHtml('Javadoc ' + id + ': ' + p[0], p[1]); });
    liste(d.uebersetzung).forEach(function (z, i) {
      if (!Array.isArray(z) || z.length !== 2) fehlerMelden('Javadoc ' + id + ': uebersetzung Zeile ' + (i + 1) + ' braucht [Teil, Text]');
      else pruefeHtml('Javadoc ' + id + ': uebersetzung ' + z[0], z[1]);
    });
    var kt = kopfTeile(d.kopf || '');
    if (!kt) { fehlerMelden('Javadoc ' + id + ': Methodenkopf nicht lesbar: ' + d.kopf); kt = { typ: null, name: '?', params: [] }; }
    var pn = liste(d.param).map(function (p) { return p[0]; });
    kt.params.forEach(function (p) { if (pn.indexOf(p) < 0) fehlerMelden('Javadoc ' + id + ': Parameter ' + p + ' hat kein @param'); });
    pn.forEach(function (p) { if (kt.params.indexOf(p) < 0) fehlerMelden('Javadoc ' + id + ': @param ' + p + ' steht nicht im Methodenkopf'); });
    var mitRueck = kt.typ && kt.typ !== 'void';
    if (mitRueck && !d.rueckgabe) fehlerMelden('Javadoc ' + id + ': Rückgabetyp ' + kt.typ + ', aber kein @return (rueckgabe)');
    if (!mitRueck && d.rueckgabe) fehlerMelden('Javadoc ' + id + ': @return bei einer Methode ohne Rückgabewert');
    box.classList.add('javadoc'); box.innerHTML = '';
    if (d.kommentar) {
      var z = ['/**'].concat(ausHtml(d.text || '').split('\n').map(function (t) { return ' * ' + t; }));
      var tags = [];
      if (d.autor) tags.push('@author ' + d.autor);
      if (d.version) tags.push('@version ' + d.version);
      if (d.seit) tags.push('@since ' + d.seit);
      liste(d.param).forEach(function (p) { tags.push('@param ' + p[0] + ' ' + ausHtml(p[1])); });
      if (d.rueckgabe) tags.push('@return ' + ausHtml(d.rueckgabe));
      liste(d.wirft).forEach(function (p) { tags.push('@throws ' + p[0] + ' ' + ausHtml(p[1])); });
      liste(d.siehe).forEach(function (t) { tags.push('@see ' + t); });
      if (d.veraltet) tags.push('@deprecated ' + ausHtml(d.veraltet));
      if (tags.length) z.push(' *');
      tags.forEach(function (t) { z.push(' * ' + t); });
      z.push(' */');
      var n = z.length;
      z.push(d.kopf + (/[;{]\s*$/.test(rein(d.kopf)) ? '' : ' {'));
      box.appendChild(el('div', 'datei-name', 'So steht es im Code'));
      var cb = codeBlock(z.map(function (t, i) { return i < n ? '' : t; }), {});
      /* Kommentarzeilen ganz als Kommentar zeigen (grau), nur die Tags violett */
      cb.querySelectorAll('.ln').forEach(function (ln, i) {
        if (i < n) ln.querySelector('.txt').innerHTML = '<span class="cm">' + esc(z[i]).replace(/(@\w+)/, '<span class="r-violett">$1</span>') + '</span>';
      });
      box.appendChild(cb);
    }
    var ans = el('div', 'jd-ansicht');
    ans.appendChild(el('div', 'jd-titel', esc(d.titel || (d.kommentar ? 'So zeigt VS Code die Dokumentation (Maus über den Namen)' : 'Aus der Dokumentation'))));
    ans.appendChild(el('div', 'jd-kopf', farbe(d.kopf)));
    if (d.veraltet) ans.appendChild(el('p', 'jd-veraltet', '<b>Deprecated.</b> ' + d.veraltet));
    if (d.text) ans.appendChild(el('div', 'jd-text', d.text));
    var dl = el('dl', 'jd-tags');
    function gruppe(titel, eintraege) { if (!eintraege.length) return; dl.appendChild(el('dt', null, titel)); eintraege.forEach(function (e) { dl.appendChild(el('dd', null, e)); }); }
    gruppe('Parameters:', liste(d.param).map(function (p) { return '<code>' + esc(p[0]) + '</code> – ' + p[1]; }));
    gruppe('Returns:', d.rueckgabe ? [d.rueckgabe] : []);
    gruppe('Throws:', liste(d.wirft).map(function (p) { return '<code>' + esc(p[0]) + '</code> – ' + p[1]; }));
    gruppe('See Also:', liste(d.siehe).map(function (t) { return '<code>' + esc(t) + '</code>'; }));
    gruppe('Since:', d.seit ? [esc(d.seit)] : []);
    gruppe('Author:', d.autor ? [esc(d.autor)] : []);
    gruppe('Version:', d.version ? [esc(d.version)] : []);
    if (dl.children.length) ans.appendChild(dl);
    box.appendChild(ans);
    if (d.uebersetzung) {
      var tab = '<table class="tabelle"><tr><th>Teil</th><th>heißt</th></tr>' + liste(d.uebersetzung).map(function (z) { return '<tr><td>' + esc(z[0]) + '</td><td>' + z[1] + '</td></tr>'; }).join('') + '</table>';
      box.appendChild(el('div', 'tabelle-rahmen jd-uebersetzung', tab));
    }
    javadocs.push({ id: id, d: d, kt: kt });
  }

  /* ---------- Fächer und Kette (statisches Bild: ArrayList gegen verkettete Liste) ----------
     ketten: { id: { beschreibung: 'Text für Screenreader', reihen: [
                       { titel: 'ArrayList: nummerierte Fächer', faecher: ['"a"', '"b"'] },
                       { titel: 'LinkedList: eine Kette', glieder: ['"a"', '"b"'], doppelt: true } ] } }
     in <div id="…"></div>. faecher: Fächer mit Nummer („Fach 0“ …); glieder: Glieder einer verketteten Liste mit Pfeil
     dazwischen (doppelt: true = ⇄, jedes Glied kennt Nachfolger und Vorgänger; sonst → nur den Nachfolger). Werte als Text. */
  var KETTE_FELDER = ['beschreibung', 'reihen'], KETTE_REIHE = ['titel', 'faecher', 'glieder', 'doppelt'];
  var ketten = [];
  function bauKette(id, d) {
    var box = document.getElementById(id);
    if (!box) { fehlerMelden('Kette ' + id + ': kein Element mit dieser id'); return; }
    Object.keys(d).forEach(function (k) { if (KETTE_FELDER.indexOf(k) < 0) fehlerMelden('Kette ' + id + ': unbekanntes Feld "' + k + '"'); });
    box.classList.add('kette-bild'); box.innerHTML = '';
    if (d.beschreibung) { box.setAttribute('role', 'group'); box.setAttribute('aria-label', d.beschreibung); }
    liste(d.reihen).forEach(function (r, i) {
      Object.keys(r).forEach(function (k) { if (KETTE_REIHE.indexOf(k) < 0) fehlerMelden('Kette ' + id + ', Reihe ' + (i + 1) + ': unbekanntes Feld "' + k + '"'); });
      if (!r.faecher === !r.glieder) fehlerMelden('Kette ' + id + ', Reihe ' + (i + 1) + ': genau eins von faecher oder glieder angeben');
      if (r.titel) box.appendChild(el('h3', null, r.titel));
      var html = r.faecher
        ? liste(r.faecher).map(function (w, j) { return '<span class="kette-fach"><small>Fach ' + j + '</small>' + esc(w) + '</span>'; }).join('')
        : liste(r.glieder).map(function (w) { return '<span class="kette-glied">' + esc(w) + '</span>'; })
            .join('<span class="kette-pfeil" aria-hidden="true">' + (r.doppelt ? '⇄' : '→') + '</span>');
      box.appendChild(el('div', 'kette-reihe', html));
    });
    ketten.push({ id: id, d: d });
  }

  /* ---------- Diagramme als SVG (UML-Klassendiagramm, Sequenzdiagramm) ----------
     Text in Diagrammen darf «farbe:…» enthalten (pink, tuerkis, orange: Markierung; typ: Rahmen; violett: Schrift).
     Schrift ist monospace; Breiten werden aus der Zeichenzahl berechnet (0,6 em je Zeichen). Hell/dunkel über CSS-Variablen.
     Breite: Das SVG schrumpft bis auf 70 %; ist es dann noch zu breit, scrollt nur das Diagramm seitlich. Damit es bei 390 px
     ganz passt, höchstens etwa 480 px breit planen (der Klicktest meldet groesse=BxH). */
  var D_SCHRIFT = 13, D_CW = D_SCHRIFT * 0.6, D_ZH = 19;
  function stuecke(s) {
    var out = [], last = 0; s = String(s);
    s.replace(MARK, function (m, f, t, pos) { if (pos > last) out.push({ t: s.slice(last, pos) }); out.push({ f: f, t: t }); last = pos + m.length; return m; });
    if (last < s.length) out.push({ t: s.slice(last) });
    return out;
  }
  function zahl(x) { return Math.round(x * 10) / 10; }
  /* Eine Textzeile mit Rollenfarben; x = linker Rand, y = Grundlinie. */
  function svgZeile(x, y, s, cls) {
    var hinter = '', text = '', pos = 0;
    stuecke(s).forEach(function (st) {
      var w = st.t.length * D_CW, x0 = x + pos * D_CW;
      if (st.f === 'typ') hinter += '<rect class="d-typ" x="' + zahl(x0 - 2) + '" y="' + zahl(y - D_SCHRIFT + 1) + '" width="' + zahl(w + 4) + '" height="' + (D_SCHRIFT + 4) + '" rx="3"/>';
      else if (st.f === 'pink' || st.f === 'tuerkis' || st.f === 'orange')
        hinter += '<rect class="d-' + st.f + '" x="' + zahl(x0 - 1) + '" y="' + zahl(y - D_SCHRIFT + 1) + '" width="' + zahl(w + 2) + '" height="' + (D_SCHRIFT + 4) + '" rx="2"/>' +
          '<rect class="d-' + st.f + '-strich" x="' + zahl(x0 - 1) + '" y="' + zahl(y + 3) + '" width="' + zahl(w + 2) + '" height="2"/>';
      text += '<tspan' + (st.f === 'violett' ? ' class="d-violett"' : st.f === 'blau' ? ' class="d-blau"' : '') + '>' + esc(st.t) + '</tspan>';
      pos += st.t.length;
    });
    return hinter + '<text x="' + zahl(x) + '" y="' + zahl(y) + '"' + (cls ? ' class="' + cls + '"' : '') + '>' + text + '</text>';
  }
  function svgRahmen(box, inhalt, b, h, titel) {
    box.classList.add('diagramm'); box.innerHTML = '';
    var w = Math.ceil(b), hh = Math.ceil(h);
    var rahmen = el('div', 'diagramm-rahmen');
    rahmen.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 ' + w + ' ' + hh + '" width="' + w + '" height="' + hh + '" style="min-width:' + Math.ceil(w * 0.7) + 'px" role="img" aria-label="' + esc(titel || 'Diagramm') + '">' + inhalt + '</svg>';
    box.appendChild(rahmen);
    return { breite: w, hoehe: hh };
  }
  function teileOben(s) {  // an Kommas auf oberster Ebene trennen (Map<String, Integer> bleibt ganz)
    var r = [], t = 0, a = '';
    (s + ',').split('').forEach(function (c) { if (c === '<') t++; if (c === '>') t--; if (c === ',' && t === 0) { if (a.trim()) r.push(a.trim()); a = ''; } else a += c; });
    return r;
  }
  /* UML-Mitglied: '- name: String', '+ getName(): String', '+ Lamp(id: String)', 'static + count: int', 'abstract + minutes(): int', 'SMALL' */
  function umlMitglied(roh) {
    var m = /^((?:static |abstract )*)(.*)$/.exec(String(roh).trim()), r = m[2];
    var info = { statisch: /static /.test(m[1]), abstrakt: /abstract /.test(m[1]) };
    if (r.indexOf('«') >= 0) { info.s = r; return info; }
    var mm = /^([+\-#~])?\s*([^(:=]+?)\s*(?:\((.*)\))?\s*(?::\s*([^=]+?))?\s*(?:=\s*(.+))?$/.exec(r);
    if (!mm) return null;
    var s = (mm[1] ? '«violett:' + mm[1] + '» ' : '') + mm[2].trim();
    if (mm[3] !== undefined) s += '(' + teileOben(mm[3]).map(function (p) { var q = /^(\w+)\s*:\s*(.+)$/.exec(p); return q ? q[1] + ': «typ:' + q[2] + '»' : p; }).join(', ') + ')';
    if (mm[4]) s += ': «typ:' + mm[4].trim() + '»';
    if (mm[5]) s += ' = ' + mm[5].trim();
    info.s = s; return info;
  }
  var UML_ARTEN = ['klasse', 'abstrakt', 'interface', 'enum'];
  var UML_BEZIEHUNGEN = ['assoziation', 'aggregation', 'komposition', 'vererbung', 'realisierung', 'abhaengigkeit'];
  var umls = [];
  /* uml: { id: { titel, klassen: [{ name, art, spalte, zeile, attribute: [..], operationen: [..] }],
                  beziehungen: [{ von, nach, art, mult: [beiVon, beiNach], rolle: [beiVon, beiNach], name, navigierbar: true }] } }
     art der Beziehung: assoziation | aggregation | komposition (Raute bei von = das Ganze) | vererbung | realisierung (Dreieck bei nach)
     | abhaengigkeit. navigierbar: Pfeilspitze bei nach (nur Assoziation, Aggregation, Komposition). */
  function bauUml(id, d) {
    var box = document.getElementById(id);
    if (!box) { fehlerMelden('UML ' + id + ': kein Element mit dieser id'); return; }
    var PAD = 10, GX = 76, GY = 64, M = 14, F = 'UML ' + id + ': ';
    var k = {}, belegt = {};
    liste(d.klassen).forEach(function (c) {
      if (UML_ARTEN.indexOf(c.art || 'klasse') < 0) fehlerMelden(F + c.name + ': unbekannte art ' + c.art);
      var platz = (c.spalte || 0) + '/' + (c.zeile || 0);
      if (belegt[platz]) fehlerMelden(F + c.name + ' und ' + belegt[platz] + ' stehen auf demselben Platz ' + platz);
      belegt[platz] = c.name;
      var kopf = [];
      if (c.art === 'interface') kopf.push('«violett:«interface»»');
      if (c.art === 'abstrakt') kopf.push('«violett:«abstract»»');
      if (c.art === 'enum') kopf.push('«violett:«enumeration»»');
      kopf.push('«pink:' + c.name + '»');
      var teile = [c.attribute, c.operationen].map(function (t) {
        if (t === undefined) return null;
        return liste(t).map(function (x) { var u = umlMitglied(x); if (!u) { fehlerMelden(F + c.name + ': nicht lesbar: ' + x); u = { s: String(x) }; } return u; });
      });
      var zeilen = kopf.slice();
      teile.forEach(function (t) { if (t) t.forEach(function (u) { zeilen.push(u.s); }); });
      var breit = Math.max.apply(null, zeilen.map(function (t) { return rein(t).length; }));
      var w = Math.max(96, breit * D_CW + 2 * PAD), h = kopf.length * D_ZH + 10;
      teile.forEach(function (t) { if (t) h += t.length ? t.length * D_ZH + 8 : 10; });
      k[c.name] = { c: c, kopf: kopf, teile: teile, w: w, h: h, sp: c.spalte || 0, ze: c.zeile || 0 };
    });
    var colW = [], rowH = [];
    Object.keys(k).forEach(function (n) { var b = k[n]; colW[b.sp] = Math.max(colW[b.sp] || 0, b.w); rowH[b.ze] = Math.max(rowH[b.ze] || 0, b.h); });
    function summe(a, bis, gap) { var s_ = M; for (var i = 0; i < bis; i++) s_ += (a[i] || 0) + gap; return s_; }
    var svg = '';
    Object.keys(k).forEach(function (n) {
      var b = k[n];
      b.x = summe(colW, b.sp, GX) + ((colW[b.sp] || 0) - b.w) / 2;
      b.y = summe(rowH, b.ze, GY) + ((rowH[b.ze] || 0) - b.h) / 2;
      b.cx = b.x + b.w / 2; b.cy = b.y + b.h / 2;
    });
    var gesamtB = summe(colW, colW.length, GX) - GX + M, gesamtH = summe(rowH, rowH.length, GY) - GY + M;
    // Linien zuerst, Kästen darüber
    var linien = '', marken = '';
    function rand(b, zx, zy) {
      var dx = zx - b.cx, dy = zy - b.cy, t = Math.min(dx ? (b.w / 2) / Math.abs(dx) : Infinity, dy ? (b.h / 2) / Math.abs(dy) : Infinity);
      return { x: b.cx + dx * t, y: b.cy + dy * t };
    }
    function pkt(p) { return zahl(p.x) + ',' + zahl(p.y); }
    liste(d.beziehungen).forEach(function (r, i) {
      var a = k[r.von], b = k[r.nach], art = r.art || 'assoziation';
      if (!a || !b) { fehlerMelden(F + 'Beziehung ' + (i + 1) + ': Klasse ' + (!a ? r.von : r.nach) + ' gibt es nicht'); return; }
      if (UML_BEZIEHUNGEN.indexOf(art) < 0) { fehlerMelden(F + 'Beziehung ' + (i + 1) + ': unbekannte art ' + art); return; }
      if (r.mult && r.mult.length !== 2) fehlerMelden(F + 'Beziehung ' + (i + 1) + ': mult braucht zwei Einträge [bei von, bei nach]');
      var p = rand(a, b.cx, b.cy), q = rand(b, a.cx, a.cy);
      var dx = q.x - p.x, dy = q.y - p.y, len = Math.sqrt(dx * dx + dy * dy) || 1, ux = dx / len, uy = dy / len, nx = -uy, ny = ux;
      var gestrichelt = art === 'realisierung' || art === 'abhaengigkeit';
      linien += '<line class="d-linie' + (gestrichelt ? ' gestrichelt' : '') + '" x1="' + zahl(p.x) + '" y1="' + zahl(p.y) + '" x2="' + zahl(q.x) + '" y2="' + zahl(q.y) + '"/>';
      if (art === 'vererbung' || art === 'realisierung') {
        marken += '<polygon class="d-hohl" points="' + pkt(q) + ' ' + pkt({ x: q.x - 15 * ux + 8 * nx, y: q.y - 15 * uy + 8 * ny }) + ' ' + pkt({ x: q.x - 15 * ux - 8 * nx, y: q.y - 15 * uy - 8 * ny }) + '"/>';
      }
      if (art === 'aggregation' || art === 'komposition') {
        marken += '<polygon class="' + (art === 'komposition' ? 'd-voll' : 'd-hohl') + '" points="' + pkt(p) + ' ' + pkt({ x: p.x + 10 * ux + 6 * nx, y: p.y + 10 * uy + 6 * ny }) + ' ' +
          pkt({ x: p.x + 20 * ux, y: p.y + 20 * uy }) + ' ' + pkt({ x: p.x + 10 * ux - 6 * nx, y: p.y + 10 * uy - 6 * ny }) + '"/>';
      }
      if (r.navigierbar || art === 'abhaengigkeit') {
        marken += '<polyline class="d-pfeil" points="' + pkt({ x: q.x - 11 * ux + 6 * nx, y: q.y - 11 * uy + 6 * ny }) + ' ' + pkt(q) + ' ' + pkt({ x: q.x - 11 * ux - 6 * nx, y: q.y - 11 * uy - 6 * ny }) + '"/>';
      }
      function beschrifte(t, ende, seite, farbe_) {
        if (!t) return;
        var e = ende === 0 ? p : q, rx = ende === 0 ? ux : -ux, ry = ende === 0 ? uy : -uy, abst = 22;
        var cx = e.x + abst * rx + seite * 8 * nx, cy = e.y + abst * ry + seite * 8 * ny, l = rein(t).length * D_CW, links;
        /* senkrechte Linie: Text rechts oder links neben die Linie; waagerechte: mittig darüber oder darunter */
        if (Math.abs(ux) < 0.5) links = seite * nx > 0 ? cx + 2 : cx - l - 2;
        else { links = cx - l / 2; cy += seite * ny > 0 ? 6 : -2; }
        marken += svgZeile(links, cy + 4, farbe_ ? '«' + farbe_ + ':' + t + '»' : t, 'd-klein');
      }
      liste(r.mult).forEach(function (t, j) {  // '0..* {ordered}': Multiplizität türkis, Eigenschaft ohne Rolle
        var m = /^([\d.*]+)(.*)$/.exec(t || '');
        beschrifte(m ? '«tuerkis:' + m[1] + '»' + m[2] : t, j, 1, null);
      });
      liste(r.rolle).forEach(function (t, j) { beschrifte(t, j, -1, null); });
      if (r.name) { var mx = (p.x + q.x) / 2 - 14 * nx, my = (p.y + q.y) / 2 - 14 * ny, l2 = rein(r.name).length * D_CW; marken += svgZeile(mx - l2 / 2, my + 4, r.name, 'd-name'); }
    });
    var kaesten = '';
    Object.keys(k).forEach(function (n) {
      var b = k[n], y = b.y + 6;
      kaesten += '<rect class="d-kasten" x="' + zahl(b.x) + '" y="' + zahl(b.y) + '" width="' + zahl(b.w) + '" height="' + zahl(b.h) + '"/>';
      b.kopf.forEach(function (t) { y += D_ZH; kaesten += svgZeile(b.cx - rein(t).length * D_CW / 2, y - 4, t, b.c.art === 'abstrakt' && /pink/.test(t) ? 'd-kursiv' : null); });
      y += 4;
      b.teile.forEach(function (t) {
        if (!t) return;
        kaesten += '<line class="d-linie" x1="' + zahl(b.x) + '" y1="' + zahl(y) + '" x2="' + zahl(b.x + b.w) + '" y2="' + zahl(y) + '"/>';
        y += t.length ? 4 : 10;
        t.forEach(function (u) { y += D_ZH; kaesten += svgZeile(b.x + PAD, y - 5, u.s, (u.statisch ? 'd-static' : '') + (u.abstrakt ? ' d-kursiv' : '')); });
        if (t.length) y += 4;
      });
    });
    var g = svgRahmen(box, linien + kaesten + marken, gesamtB, gesamtH, d.titel || 'UML-Klassendiagramm');
    umls.push({ id: id, d: d, groesse: g });
  }

  /* sequenz: { id: { titel, teilnehmer: [{ name, klasse }],
                      nachrichten: [{ von, nach, text, art: 'sync' | 'async' | 'antwort' } | { ref: 'Name', ueber: [teilnehmer] }],
                      fragmente: [{ art: 'alt' | 'loop' | 'opt', bedingung, von, bis, sonst, sonstBedingung }] } }
     von/nach: Name eines Teilnehmers. Fragmente: von/bis = Nummer der ersten/letzten Nachricht (ab 1), sonst = Nummer der ersten
     Nachricht im [else]-Teil. Aktivitätsbalken entstehen selbst: Aufruf (sync) bis zur passenden Antwort. */
  var SEQ_ARTEN = ['sync', 'async', 'antwort'];
  var sequenzen = [];
  function bauSequenz(id, d) {
    var box = document.getElementById(id);
    if (!box) { fehlerMelden('Sequenz ' + id + ': kein Element mit dieser id'); return; }
    var F = 'Sequenz ' + id + ': ', M = 14, ROW = 42, ACT = 10;
    var tn = liste(d.teilnehmer), idx = {};
    var kopfT = tn.map(function (t) { return '«pink:' + t.name + '»' + (t.klasse ? ' : «typ:' + t.klasse + '»' : ''); });
    var nachr = liste(d.nachrichten);
    var textMax = Math.max.apply(null, [0].concat(nachr.map(function (n) { return rein(n.text || n.ref || '').length; })));
    var SP = Math.max(150, Math.max.apply(null, kopfT.map(function (t) { return rein(t).length * D_CW + 24; })), Math.min(260, textMax * D_CW + 30));
    tn.forEach(function (t, i) { idx[t.name] = i; });
    function xs(n) { return M + idx[n] * SP + SP / 2; }
    var kopfH = 32, y0 = M + kopfH + 30;
    /* Platz für die Beschriftung der Fragmente: über ihrer ersten Nachricht und über dem [else]-Teil eine Zeile mehr */
    var extra = nachr.map(function () { return 0; });
    liste(d.fragmente).forEach(function (f) { if (f.von >= 1 && f.von <= nachr.length) extra[f.von - 1] += 24; if (f.sonst >= 1 && f.sonst <= nachr.length) extra[f.sonst - 1] += 22; });
    function zy(i) { var y = y0 + i * ROW; for (var j = 0; j <= i && j < extra.length; j++) y += extra[j]; return y; }
    var hoehe = zy(nachr.length) + 6, breite = 2 * M + tn.length * SP;
    var svg = '';
    tn.forEach(function (t, i) {
      var x = M + i * SP + 8, w = SP - 16;
      svg += '<line class="d-linie gestrichelt" x1="' + zahl(xs(t.name)) + '" y1="' + (M + kopfH) + '" x2="' + zahl(xs(t.name)) + '" y2="' + zahl(hoehe) + '"/>';
      svg += '<rect class="d-kasten" x="' + zahl(x) + '" y="' + M + '" width="' + zahl(w) + '" height="' + kopfH + '"/>';
      svg += svgZeile(xs(t.name) - rein(kopfT[i]).length * D_CW / 2, M + 21, kopfT[i]);
    });
    // Aktivitätsbalken
    var offen = [], balken = [], tiefe = {};
    nachr.forEach(function (n, i) {
      if (n.ref) return;
      if (idx[n.von] === undefined || idx[n.nach] === undefined) { fehlerMelden(F + 'Nachricht ' + (i + 1) + ': Teilnehmer ' + (idx[n.von] === undefined ? n.von : n.nach) + ' gibt es nicht'); return; }
      if (SEQ_ARTEN.indexOf(n.art || 'sync') < 0) fehlerMelden(F + 'Nachricht ' + (i + 1) + ': unbekannte art ' + n.art);
      if ((n.art || 'sync') === 'sync' && n.von !== n.nach) { tiefe[n.nach] = (tiefe[n.nach] || 0) + 1; offen.push({ wer: n.nach, von: i, tiefe: tiefe[n.nach] - 1 }); }
      if (n.art === 'antwort') {
        var zu = false;
        for (var j = offen.length - 1; j >= 0; j--) if (offen[j].wer === n.von) { offen[j].bis = i; balken.push(offen.splice(j, 1)[0]); tiefe[n.von]--; zu = true; break; }
        if (!zu) for (var b2 = balken.length - 1; b2 >= 0; b2--) if (balken[b2].wer === n.von) { balken[b2].bis = i; break; }  // zweite Antwort, z. B. im [else]-Teil
      }
    });
    offen.forEach(function (o) { o.bis = nachr.length - 1; balken.push(o); });
    var erster = nachr.filter(function (n) { return !n.ref; })[0];
    if (erster && idx[erster.von] !== undefined) balken.unshift({ wer: erster.von, von: 0, bis: nachr.length - 1, tiefe: -1, start: true });
    balken.forEach(function (b) {
      var x = xs(b.wer) - ACT / 2 + Math.max(0, b.tiefe) * 5, y1 = zy(b.von) - (b.start ? 14 : 0), y2 = zy(b.bis) + 8;
      svg += '<rect class="d-aktiv" x="' + zahl(x) + '" y="' + zahl(y1) + '" width="' + ACT + '" height="' + zahl(Math.max(12, y2 - y1)) + '"/>';
    });
    // Fragmente
    liste(d.fragmente).forEach(function (f, i) {
      if (['alt', 'loop', 'opt'].indexOf(f.art) < 0) fehlerMelden(F + 'Fragment ' + (i + 1) + ': unbekannte art ' + f.art);
      if (!(f.von >= 1 && f.bis >= f.von && f.bis <= nachr.length)) { fehlerMelden(F + 'Fragment ' + (i + 1) + ': von/bis passen nicht zu den Nachrichten (ab 1 gezählt)'); return; }
      var beteiligt = [];
      for (var j = f.von - 1; j < f.bis; j++) { var n = nachr[j]; liste(n.ref ? n.ueber : [n.von, n.nach]).forEach(function (t) { if (idx[t] !== undefined) beteiligt.push(idx[t]); }); }
      var lo = Math.min.apply(null, beteiligt), hi = Math.max.apply(null, beteiligt);
      /* verschachtelt: innere Fragmente etwas eingerückt; beginnen mehrere in derselben Zeile, steht das äußere höher */
      var alle = liste(d.fragmente), tiefe_ = alle.filter(function (g) { return g !== f && g.von <= f.von && g.bis >= f.bis && !(g.von === f.von && g.bis === f.bis && alle.indexOf(g) > i); }).length;
      var stapel = alle.filter(function (g) { return g.von === f.von && g.von <= f.von && g.bis <= f.bis && (g === f || g.bis < f.bis || alle.indexOf(g) > i); }).length;
      var x1 = M + lo * SP + 4 + tiefe_ * 8, x2 = M + (hi + 1) * SP - 4 - tiefe_ * 8, y1 = zy(f.von - 1) - 20 - 24 * stapel, y2 = zy(f.bis - 1) + 16 - tiefe_ * 4;
      svg += '<rect class="d-fragment" x="' + zahl(x1) + '" y="' + zahl(y1) + '" width="' + zahl(x2 - x1) + '" height="' + zahl(y2 - y1) + '"/>';
      var lab = f.art, lw = lab.length * D_CW + 14;
      svg += '<polygon class="d-fragment-kopf" points="' + [[x1, y1], [x1 + lw, y1], [x1 + lw, y1 + 10], [x1 + lw - 6, y1 + 17], [x1, y1 + 17]].map(function (p) { return zahl(p[0]) + ',' + zahl(p[1]); }).join(' ') + '"/>';
      svg += svgZeile(x1 + 5, y1 + 13, '«violett:' + lab + '»', 'd-klein');
      if (f.bedingung) svg += svgZeile(x1 + lw + 8, y1 + 13, '«orange:[' + f.bedingung + ']»', 'd-klein');
      if (f.sonst) {
        if (!(f.sonst > f.von && f.sonst <= f.bis)) fehlerMelden(F + 'Fragment ' + (i + 1) + ': sonst muss zwischen von und bis liegen');
        var ys = zy(f.sonst - 1) - 38;
        svg += '<line class="d-linie gestrichelt" x1="' + zahl(x1) + '" y1="' + zahl(ys) + '" x2="' + zahl(x2) + '" y2="' + zahl(ys) + '"/>';
        svg += svgZeile(x1 + 8, ys + 15, '«orange:[' + (f.sonstBedingung || 'else') + ']»', 'd-klein');
      }
    });
    // Nachrichten
    nachr.forEach(function (n, i) {
      var y = zy(i);
      if (n.ref) {
        var ib = liste(n.ueber).map(function (t) { if (idx[t] === undefined) fehlerMelden(F + 'ref ' + n.ref + ': Teilnehmer ' + t + ' gibt es nicht'); return idx[t] || 0; });
        var a1 = M + Math.min.apply(null, ib) * SP + 10, a2 = M + (Math.max.apply(null, ib) + 1) * SP - 10;
        svg += '<rect class="d-kasten" x="' + zahl(a1) + '" y="' + zahl(y - 18) + '" width="' + zahl(a2 - a1) + '" height="28"/>';
        svg += '<polygon class="d-fragment-kopf" points="' + [[a1, y - 18], [a1 + 32, y - 18], [a1 + 32, y - 9], [a1 + 26, y - 3], [a1, y - 3]].map(function (p) { return zahl(p[0]) + ',' + zahl(p[1]); }).join(' ') + '"/>';
        svg += svgZeile(a1 + 5, y - 7, '«violett:ref»', 'd-klein');
        svg += svgZeile((a1 + a2) / 2 - rein(n.ref).length * D_CW / 2, y + 1, n.ref);
        return;
      }
      if (idx[n.von] === undefined || idx[n.nach] === undefined) return;
      var art = n.art || 'sync', xa = xs(n.von), xb = xs(n.nach), text = n.text || '';
      if (n.von === n.nach) {
        var xr = xa + ACT / 2;
        svg += '<polyline class="d-linie' + (art === 'antwort' ? ' gestrichelt' : '') + '" fill="none" points="' + [[xr, y - 8], [xr + 32, y - 8], [xr + 32, y + 8], [xr + 5, y + 8]].map(function (p) { return zahl(p[0]) + ',' + zahl(p[1]); }).join(' ') + '"/>';
        svg += '<polygon class="d-voll" points="' + [[xr + 5, y + 8], [xr + 14, y + 4], [xr + 14, y + 12]].map(function (p) { return zahl(p[0]) + ',' + zahl(p[1]); }).join(' ') + '"/>';
        svg += svgZeile(xr + 38, y + 4, text, 'd-klein');
        return;
      }
      var rechts = xb > xa, x1 = xa + (rechts ? ACT / 2 : -ACT / 2), x2 = xb + (rechts ? -ACT / 2 : ACT / 2), s_ = rechts ? 1 : -1;
      svg += '<line class="d-linie' + (art === 'antwort' ? ' gestrichelt' : '') + '" x1="' + zahl(x1) + '" y1="' + y + '" x2="' + zahl(x2) + '" y2="' + y + '"/>';
      if (art === 'sync') svg += '<polygon class="d-voll" points="' + zahl(x2) + ',' + y + ' ' + zahl(x2 - s_ * 10) + ',' + (y - 5) + ' ' + zahl(x2 - s_ * 10) + ',' + (y + 5) + '"/>';
      else svg += '<polyline class="d-pfeil" points="' + zahl(x2 - s_ * 10) + ',' + (y - 5) + ' ' + zahl(x2) + ',' + y + ' ' + zahl(x2 - s_ * 10) + ',' + (y + 5) + '"/>';
      svg += svgZeile((x1 + x2) / 2 - rein(text).length * D_CW / 2, y - 7, text, 'd-klein');
    });
    var g = svgRahmen(box, svg, breite, hoehe, d.titel || 'Sequenzdiagramm');
    sequenzen.push({ id: id, d: d, groesse: g });
  }

  /* ---------- Fehler in den Kapiteldaten sichtbar machen ---------- */

  var datenfehler = [];
  function fehlerMelden(text) {
    datenfehler.push(text);
    if (window.console) console.error('Crashkurs: ' + text);
  }

  /* ---------- Start ---------- */

  /* Kein Zeilenumbruch mitten in -> (Lambda-Pfeil) in <code> im Fließtext: Der Browser bräche sonst nach dem - um. */
  function pfeileZusammen(wurzel) {
    if (!wurzel || !wurzel.querySelectorAll) return;
    wurzel.querySelectorAll('code').forEach(function (c) {
      if (c.textContent.indexOf('->') < 0) return;
      var w = document.createTreeWalker(c, NodeFilter.SHOW_TEXT), knoten = [];
      while (w.nextNode()) if (w.currentNode.nodeValue.indexOf('->') >= 0 && !w.currentNode.parentNode.classList.contains('pfeil-ganz')) knoten.push(w.currentNode);
      knoten.forEach(function (t) {
        var frag = document.createDocumentFragment();
        t.nodeValue.split('->').forEach(function (stueck, i) {
          if (i) frag.appendChild(el('span', 'pfeil-ganz')).textContent = '->';
          if (stueck) frag.appendChild(document.createTextNode(stueck));
        });
        t.parentNode.replaceChild(frag, t);
      });
    });
  }

  function standalone() {
    var wurzel = document.documentElement;
    if (!getComputedStyle(wurzel).getPropertyValue('--background').trim()) wurzel.classList.add('standalone');
  }
  var selbsttest = null;
  function start(cfg) {
    standalone();
    kapitelNr = cfg.nr;
    legendeKapitel = cfg.legende || {};
    bauNavigation(cfg.nr);
    var ls = cfg.laeufe || {};
    Object.keys(ls).forEach(function (id) { bauLauf(id, ls[id]); });
    document.querySelectorAll('.code[data-code]').forEach(function (d) {
      var start_ = Number(d.getAttribute('data-start')) || 1;
      var neu = codeBlock(d.getAttribute('data-code').split('\n'), { start: start_ });
      d.innerHTML = neu.innerHTML;
      var rot = (d.getAttribute('data-rot') || '').split(',').filter(Boolean).map(Number);
      var gelb = (d.getAttribute('data-gelb') || '').split(',').filter(Boolean).map(Number);
      d.querySelectorAll('.ln').forEach(function (ln, i) {
        if (rot.indexOf(start_ + i) >= 0) ln.classList.add('wirft');
        if (gelb.indexOf(start_ + i) >= 0) ln.classList.add('cur');
      });
      /* data-legende: 'nein', 'ja' (auch in Fehlerkästen) oder eigene Texte wie 'pink=Name der Methode; tuerkis=Parameter' */
      var will = d.getAttribute('data-legende'), eigene = null;
      if (will && will.indexOf('=') > 0) {
        eigene = {};
        will.split(';').forEach(function (t) { var p = t.split('='); if (p[1]) eigene[p[0].trim()] = p[1].trim(); });
        will = 'ja';
      }
      if (will !== 'nein' && (will === 'ja' || !d.closest('.fehler'))) {
        var lg = legende(d, eigene);
        if (lg) d.parentNode.insertBefore(lg, d.nextSibling);
      }
    });
    var jd = cfg.javadoc || {}, um = cfg.uml || {}, sq = cfg.sequenz || {}, kt = cfg.ketten || {};
    Object.keys(jd).forEach(function (id) { bauJavadoc(id, jd[id]); });
    Object.keys(kt).forEach(function (id) { bauKette(id, kt[id]); });
    Object.keys(um).forEach(function (id) { bauUml(id, um[id]); });
    Object.keys(sq).forEach(function (id) { bauSequenz(id, sq[id]); });
    bauFehler(cfg.fehler || []);
    bauFragen(cfg.fragen || []);
    bauAufgaben(cfg.aufgaben || []);
    pfeileZusammen(document.querySelector('main.kurs') || document.body);
    selbsttest = cfg.selbsttest || null;
  }
  function startseite() {
    standalone();
    var ziel = document.getElementById('uebersicht');
    if (ziel) { ziel.classList.add('uebersicht'); ziel.appendChild(kapitelListe(null, true)); }
    var erstes = KAPITEL.filter(function (k) { return sichtbar(k); })[0];
    document.querySelectorAll('a[data-erstes-kapitel]').forEach(function (a) { if (erstes) a.href = erstes.datei; });
    /* data-kapitel="N": Element (z. B. Zeile in „Was du wo lernst“) nur, wenn Kapitel N sichtbar ist;
       data-ohne-kapitel="N": nur, solange Kapitel N ausgeblendet ist. Entfernt statt versteckt, damit kein Link bleibt. */
    function an(n) { var k = KAPITEL.filter(function (x) { return x.nr === Number(n); })[0]; return !!k && sichtbar(k); }
    document.querySelectorAll('[data-kapitel]').forEach(function (e) { if (!an(e.getAttribute('data-kapitel'))) e.remove(); });
    document.querySelectorAll('[data-ohne-kapitel]').forEach(function (e) { if (an(e.getAttribute('data-ohne-kapitel'))) e.remove(); });
  }

  /* ---------- Klicktest: klickt alles durch und liefert ein Protokoll ---------- */

  function wertText(e) {
    var f = e.querySelector('.faecher');
    if (f) return '[' + [].map.call(f.children, function (c) { var k = c.cloneNode(true), sm = k.querySelector('small'); if (sm) sm.remove(); return k.textContent.replace(/\s+/g, ' ').trim(); }).join(',') + ']';
    return e.textContent.replace(/\s+/g, ' ').trim();
  }
  function pruefen() {
    var o = [], log = function (x) { o.push(x); }, schonGemeldet = datenfehler.length;
    datenfehler.forEach(function (t) { log('DATENFEHLER ' + t); });
    var nav = document.querySelector('.kopf');
    if (nav) log('NAV ' + nav.textContent + ' | ' + [].map.call(document.querySelectorAll('.blaettern a'), function (a) { return a.getAttribute('href'); }).join(' '));
    laeufe.forEach(function (l) {
      l.proben.forEach(function (v) {
        var b = l.box;
        l.setze(v);
        var dateien = l.dateienFuer(v), mehr = dateien.length > 1;
        var w = b.querySelector('.knopf.haupt'), n = 1, pfad = [], schritte = l.schritteFuer(v), i = 0, s;
        function stelle() {
          var cur = b.querySelector('.ln.cur');
          if (!cur) { log('  FEHLER Schritt ' + n + ': Zeile ' + s.z + ' gibt es nicht'); return '?'; }
          var name = '';
          if (mehr) { var kopf = cur.closest('.datei').querySelector('.datei-name'); name = (kopf ? kopf.firstChild.textContent : '') + ':'; }
          return name + cur.querySelector('.nr').textContent + (cur.classList.contains('wirft') ? '!' : '');
        }
        for (;;) {
          s = schritte[i];
          pfad.push(stelle());
          if (w.disabled) break;
          w.click(); n++; i++;
        }
        var vars = [].map.call(b.querySelectorAll('.var'), function (e) {
          var ber = e.closest('.bereich'), pre = ber && b.querySelectorAll('.bereich').length > 1 ? ber.querySelector('.titel').textContent + '.' : '';
          var vt = e.querySelector('.vtyp');
          return pre + e.querySelector('.name').textContent + (vt ? ':' + vt.textContent : '') + '=' + wertText(e.querySelector('.wert'));
        }).join(';');
        var zeile = l.id + ' v=' + v + ' steps=' + n + ' path=' + pfad.join('>') + ' out=' + b.querySelector('.konsole').textContent.replace(/\n/g, '/') +
          ' skip=' + [].map.call(b.querySelectorAll('.ln.skip .nr'), function (e) { return e.textContent; }).join(',') + ' vars=' + vars;
        if (s.objekte || s.statisch) zeile += ' obj=' + [].map.call(b.querySelectorAll('.karte'), function (k) {
          var r = k.querySelector('.var-reihe');
          var me = k.querySelector('.methode-aus');
          return k.querySelector('.kopf-k').textContent + (me ? '(' + me.textContent + ')' : '') + (r ? wertText(r) : '') + '{' + [].map.call(k.querySelectorAll('.attr, .abschnitt'), function (a) {
            return a.classList.contains('abschnitt') ? '«' + a.textContent + '»' : a.querySelector('.an').textContent + '=' + wertText(a.querySelector('.aw'));
          }).join(';') + '}';
        }).join(' ');
        if (s.gibt != null) zeile += ' gibt=' + textVon(s.gibt);
        log(zeile);
        b.querySelectorAll('.knopf')[1].click(); b.querySelectorAll('.knopf')[2].click();
        if (b.querySelector('.stand').textContent.indexOf('Schritt 1 von') !== 0) log('  RESET KAPUTT');
      });
    });
    javadocs.forEach(function (j) {
      log('JAVADOC ' + j.id + ' ' + rein(j.d.kopf) + ' | param=' + liste(j.d.param).map(function (p) { return p[0]; }).join(',') + ' | return=' + (j.d.rueckgabe ? 'ja' : 'nein') +
        ' | throws=' + liste(j.d.wirft).map(function (p) { return p[0]; }).join(',') + ' | kommentar=' + (j.d.kommentar ? document.getElementById(j.id).querySelectorAll('.ln').length + ' Zeilen' : 'nein') +
        (j.d.uebersetzung ? ' | uebersetzung=' + liste(j.d.uebersetzung).map(function (z) { return z[0]; }).join(',') : ''));
    });
    umls.forEach(function (u) {
      var svg = document.getElementById(u.id).querySelector('svg');
      log('UML ' + u.id + ' klassen=' + liste(u.d.klassen).map(function (c) { return c.name + '(' + (c.art || 'klasse') + ',' + liste(c.attribute).length + '/' + liste(c.operationen).length + ')'; }).join(' ') +
        ' beziehungen=' + liste(u.d.beziehungen).map(function (r) { return r.von + '-' + (r.art || 'assoziation') + (r.navigierbar ? '>' : '-') + r.nach + (r.mult ? '[' + r.mult.join('|') + ']' : ''); }).join(' ') +
        ' groesse=' + u.groesse.breite + 'x' + u.groesse.hoehe + ' texte=' + svg.querySelectorAll('text').length);
    });
    ketten.forEach(function (k) {
      log('KETTE ' + k.id + ' ' + liste(k.d.reihen).map(function (r) { return r.faecher ? 'faecher[' + liste(r.faecher).join(',') + ']' : 'glieder' + (r.doppelt ? '⇄' : '→') + '[' + liste(r.glieder).join(',') + ']'; }).join(' ') +
        ' | ' + document.getElementById(k.id).textContent.replace(/\s+/g, ' ').trim());
    });
    sequenzen.forEach(function (q) {
      var svg = document.getElementById(q.id).querySelector('svg');
      log('SEQUENZ ' + q.id + ' teilnehmer=' + liste(q.d.teilnehmer).map(function (t) { return t.name; }).join(',') +
        ' nachrichten=' + liste(q.d.nachrichten).map(function (n) { return n.ref ? 'ref:' + n.ref : n.von + '>' + n.nach + ':' + (n.art || 'sync'); }).join(' ') +
        ' fragmente=' + liste(q.d.fragmente).map(function (f) { return f.art + '[' + f.von + '-' + f.bis + ']'; }).join(',') + ' aktiv=' + svg.querySelectorAll('.d-aktiv').length + ' groesse=' + q.groesse.breite + 'x' + q.groesse.hoehe);
    });
    if (selbsttest) selbsttest(log);
    fragen.forEach(function (q, i) {
      var r = q.rueck, F = 'F' + (i + 1);
      q.box.querySelectorAll('.antwort').forEach(function (a) { a.click(); log(F + ' [' + a.textContent + '] ' + a.className.replace(' text', '') + ' | ' + r.className); });
      q.box.querySelectorAll('.code.waehlbar .ln').forEach(function (l, j) { l.click(); log(F + ' Zeile ' + l.querySelector('.nr').textContent + ' ' + l.className + ' | ' + r.className); });
      if (q.art === 'luecke') {
        var proben = q.f.proben || ['?!'].concat(liste(q.oks[0])[0]);
        proben.forEach(function (v) {
          q.inputs.forEach(function (inp, k) { inp.value = k === 0 ? v : liste(q.oks[k])[0]; });
          q.box.querySelector('.knopf.haupt').click(); log(F + ' Lücke "' + v + '" | ' + r.className);
        });
      }
      if (q.art === 'reihenfolge') {
        q.pruefe(); log(F + ' Reihenfolge ' + q.ordnung().map(function (x) { return x + 1; }).join(',') + ' | ' + r.className);
        var zielO = q.f.zeilen.map(function (_, k) { return k; });
        while (q.ordnung().join() !== zielO.join()) {
          var ord = q.ordnung(), p = 0; while (ord[p] === p) p++;
          var von = ord.indexOf(p);
          q.box.querySelectorAll('.reihe-zeile')[von].querySelectorAll('button')[0].click();
        }
        q.pruefe(); log(F + ' Reihenfolge ' + q.ordnung().map(function (x) { return x + 1; }).join(',') + ' | ' + r.className);
      }
      if (q.art === 'zuordnen') {
        q.selects.forEach(function (s) { s.selectedIndex = 1; });
        q.pruefe(); log(F + ' Zuordnung alle erste | ' + r.className + ' ' + [].map.call(q.box.querySelectorAll('tr'), function (t) { return t.className; }).join(','));
        q.selects.forEach(function (s, k) { s.value = q.f.paare[k][1]; });
        q.pruefe(); log(F + ' Zuordnung richtig | ' + r.className);
      }
    });
    document.querySelectorAll('.aufgabe input[type=checkbox]').forEach(function (c) { c.click(); log('P: ' + document.getElementById('fortschritt').textContent); });
    document.querySelectorAll('.aufgabe input[type=checkbox]').forEach(function (c) { c.click(); });
    log('details=' + document.querySelectorAll('.aufgabe details').length + ' fehlercode=' + [].map.call(document.querySelectorAll('.fehler .code'), function (e) { return e.textContent; }).join(' | '));
    var ue = document.getElementById('uebersicht');
    if (ue) log('UEBERSICHT ' + [].map.call(ue.querySelectorAll('li'), function (li) { return li.textContent; }).join(' | '));
    datenfehler.slice(schonGemeldet).filter(function (t, i, a) { return a.indexOf(t) === i; }).forEach(function (t) { log('DATENFEHLER ' + t); });
    return o.join('\n');
  }

  /* Für pruefen/lauf-java.py: Code und letzte Ausgabe jedes Laufs mit jeder Probe. */
  function laeufeAlsDaten() {
    var r = [];
    laeufe.forEach(function (l) {
      l.proben.forEach(function (v) {
        var sch = l.schritteFuer(v), letzte = sch[sch.length - 1] || {};
        r.push({ id: l.id, v: v, dateien: l.dateienFuer(v).map(function (d) { return { name: d.name || null, code: d.code.map(rein), start: d.start || 1 }; }),
          aus: liste(letzte.aus), java: l.java ? l.java(v) : null,  // { dateien, main } oder { dazu: { 'Plant.java': '…' } }
          /* Menge, Map und Schlange der letzten Momentaufnahme, so wie Java sie mit println ausgibt (lauf-java.py prüft die Reihenfolge) */
          sammlungen: liste(letzte.objekte).filter(function (o) { return o.menge || o.map || o.schlange; }).map(function (o) { return { id: o.id, titel: o.titel, text: sammlungText(o), anzahl: (o.menge || o.map || o.schlange).length }; }) });
      });
    });
    return JSON.stringify(r);
  }

  return {
    start: start, startseite: startseite, pruefen: pruefen, laeufeAlsDaten: laeufeAlsDaten, ablauf: ablauf, NULL: NULL,
    KAPITEL: KAPITEL, TEILE: TEILE,
    el: el, esc: esc, knopf: knopf, urteil: urteil, codeBlock: codeBlock, code: codeBlock, farbe: farbe, legende: legende,
    merken: merken, holen: holen, zahlwort: zahlwort, javaZahl: javaZahl, ohneMarken: ohneMarken
  };
})();

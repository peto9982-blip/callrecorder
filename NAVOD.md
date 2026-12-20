# Nahrávanie hovorov – návod

## Čo appka robí
- Pri prichádzajúcom alebo odchádzajúcom hovore sa automaticky spustí nahrávanie.
- Appka sa pokúsi o zvukový zdroj v tomto poradí: priamy zvuk hovoru (VOICE_CALL)
  → optimalizovaný zvuk hovoru (VOICE_COMMUNICATION) → bežný mikrofón (MIC).
  Na väčšine globálnych/EU telefónov Xiaomi prvé dve možnosti zlyhajú a použije
  sa mikrofón.
- Appka **už nezapína automaticky hlasitý odposluch**. V notifikácii počas
  nahrávania uvidíte, ktorý zdroj sa reálne použil.
- Po skončení hovoru nahrávanie automaticky zastaví a uloží súbor.
- Nahrávky nájdete v priečinku appky, tlačidlo v appke vám zobrazí presnú cestu.

## Čo to znamená pre kvalitu nahrávky

- Ak appka v notifikácii ukáže "priamy zvuk hovoru (obe strany)" alebo "zvuk
  hovoru (optimalizovaný)" – skvelé, zachytáva oboch.
- Ak ukáže "mikrofón zariadenia (len vaša strana...)" – bez zapnutého
  hlasitého odposluchu sa **hlas druhej strany prakticky nezachytí**, pretože
  mikrofón je ďaleko od reproduktora pri uchu. Toto nie je chyba appky, ale
  obmedzenie, ktoré Android/HyperOS zámerne vynucuje od verzie 9/10 kvôli
  súkromiu – žiadna appka z Google Play to na globálnej verzii HyperOS bez
  rootu neobíde.

## Spôsob A: Bez počítača – zostavenie v cloude cez GitHub (odporúčané)

Všetko spravíte v prehliadači v telefóne. Appku vám zostaví zadarmo server
od GitHubu (GitHub Actions), vy si na konci len stiahnete hotový .apk súbor.

1. V prehliadači telefónu choďte na **github.com** a založte si zadarmo účet
   (ak ho ešte nemáte).
2. Vpravo hore ťuknite na **+** → **New repository**. Zadajte názov napr.
   `callrecorder`, nechajte ho "Private" alebo "Public", potvrďte **Create repository**.
3. V repozitári ťuknite na **Add file → Upload files**. Nahrajte **všetky
   súbory z priečinka `CallRecorder`, ktoré ste dostali v ZIP-e** (najprv ich
   v telefóne rozbaľte appkou "Súbory/Files" – podrží sa štruktúra priečinkov
   pri výbere cez "Upload files", keď vyberiete celý rozbalený priečinok).
   Ak vám mobilný prehliadač nedovolí nahrať celý priečinok naraz, nahrávajte
   po jednotlivých podpriečinkoch (`app/src/main/...`, `.github/workflows/...`).
4. Dole potvrďte **Commit changes**.
5. Hore v repozitári choďte na záložku **Actions**. Mal by sa objaviť
   spustený workflow "Build APK" (zelená bodka = beží, zelený fajočka = hotovo,
   trvá to cca 3-5 minút).
6. Po dokončení ťuknite na dokončený beh → dole v sekcii **Artifacts**
   nájdete **CallRecorder-apk** → ťuknutím ho stiahnete do telefónu ako ZIP.
7. V appke "Súbory" rozbaľte stiahnutý ZIP – nájdete v ňom `app-debug.apk`.
8. Ťuknite naň a nainštalujte. Pri prvej inštalácii mimo Google Play vás
   telefón požiada o povolenie **"Inštalovať neznáme appky"** pre appku
   Súbory/prehliadač – povoľte to.

Ak sa workflow v záložke Actions nespustí sám, ťuknite na neho a potom na
**Run workflow** (tlačidlo vpravo hore v zozname workflow).

## Spôsob B: Cez počítač s Android Studiom

1. Stiahnite a nainštalujte **Android Studio** (zadarmo): https://developer.android.com/studio
2. Otvorte Android Studio → "Open" → vyberte priečinok `CallRecorder` (tento, čo ste dostali).
3. Počkajte, kým Android Studio stiahne potrebné knižnice (Gradle sync).
4. Pripojte telefón cez USB a zapnite na ňom **Ladenie cez USB** (Nastavenia →
   O telefóne → 7x ťuknúť na "Verzia MIUI/HyperOS" → odomkne sa vývojárske menu →
   zapnúť "Ladenie cez USB").
5. V Android Studiu kliknite na zelené tlačidlo ▶ "Run" – appka sa nainštaluje
   priamo do telefónu.

## Dôležité nastavenia na telefóne PO inštalácii

1. Otvorte appku, stlačte "Povoliť prístup k mikrofónu a hovorom" a potvrďte
   všetky povolenia.
2. Stlačte "Otvoriť nastavenia appky" a ručne:
   - zapnite **Autostart**
   - nastavte šetrenie batérie na **Bez obmedzení**
   
   Bez tohto HyperOS appku počas hovoru "uspí" a nahrávanie sa nespustí.

## Obmedzenia, o ktorých treba vedieť

- Kvalita zvuku druhej strany závisí od hlasitosti reproduktora a okolitého
  hluku – nie je to taká kvalita, ako keby appka mala priamy prístup k linke.
- Na niektorých HyperOS verziách môže systém aj napriek správnemu nastaveniu
  appku z času na čas ukončiť – ide o agresívne šetrenie batérie na strane Xiaomi.
- Právne: na Slovensku je nahrávanie vlastného hovoru (ste jeho účastníkom)
  v zásade legálne. Ak nahrávku ďalej použijete alebo zverejníte, odporúčame
  druhú stranu vopred upozorniť.

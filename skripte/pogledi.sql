CREATE VIEW Pogled_Ugovor_i_UgovorKlijent AS
SELECT
    U.IdUgovora,
    U.DatumPotpisivanja,
    U.DatumIsteka,
    U.Cijena,
    UKS.DISPECER_ZAPOSLENI_JMB,
    UKS.KLIJENT_IdKlijenta,
    UKS.POSILJKA_IdPosiljke
FROM
    UGOVOR U
JOIN
    UGOVOR_KLIJENT_SPEDICIJA UKS ON U.IdUgovora = UKS.UGOVOR_IdUgovora;
select * from Pogled_Ugovor_i_UgovorKlijent;


DROP VIEW IF EXISTS Pogled_Ugovor_i_UgovorPrevoznik;

CREATE VIEW Pogled_Ugovor_i_UgovorPrevoznik AS
SELECT
    U.IdUgovora,
    U.DatumPotpisivanja,
    U.DatumIsteka,
    U.Cijena,
    UPS.DISPECER_ZAPOSLENI_JMB,
    UPS.PREVOZNIK_IdPrevoznika,
    UPS.POSILJKA_IdPosiljke
FROM
    UGOVOR U
JOIN
    UGOVOR_PREVOZNIK_SPEDICIJA UPS ON U.IdUgovora = UPS.UGOVOR_IdUgovora;
select* from Pogled_Ugovor_i_UgovorPrevoznik;

CREATE VIEW Pogled_Posiljka_i_Ugovori AS
SELECT
    P.IdPosiljke,
    P.SifraPosiljke,
    UKS.UGOVOR_IdUgovora AS UgovorKSId,
    UKS.DISPECER_ZAPOSLENI_JMB AS KS_DispecerJMB,
    UKS.KLIJENT_IdKlijenta AS IdKlijenta,
    UPS.UGOVOR_IdUgovora AS UgovorSPId,
    UPS.DISPECER_ZAPOSLENI_JMB AS PS_DispecerJMB,
    UPS.PREVOZNIK_IdPrevoznika AS IdPrevoznika
FROM
    POSILJKA P
LEFT JOIN
    UGOVOR_KLIJENT_SPEDICIJA UKS ON P.IdPosiljke = UKS.POSILJKA_IdPosiljke
LEFT JOIN
    UGOVOR_PREVOZNIK_SPEDICIJA UPS ON P.IdPosiljke = UPS.POSILJKA_IdPosiljke;
    select * from Pogled_Posiljka_i_Ugovori;
    
    CREATE VIEW Pogled_Posiljka_i_Ugovori_SaCijenama AS
SELECT
    P.IdPosiljke,
    P.SifraPosiljke,
    UKS.UGOVOR_IdUgovora AS UgovorKSId,
    UKS.DISPECER_ZAPOSLENI_JMB AS KS_DispecerJMB,
    UKS.KLIJENT_IdKlijenta AS IdKlijenta,
    (SELECT U.Cijena FROM UGOVOR U WHERE U.IdUgovora = UKS.UGOVOR_IdUgovora) AS KS_UgovorCijena,
    UPS.UGOVOR_IdUgovora AS UgovorSPId,
    UPS.DISPECER_ZAPOSLENI_JMB AS PS_DispecerJMB,
    UPS.PREVOZNIK_IdPrevoznika AS IdPrevoznika,
    (SELECT U.Cijena FROM UGOVOR U WHERE U.IdUgovora = UPS.UGOVOR_IdUgovora) AS PS_UgovorCijena
FROM
    POSILJKA P
LEFT JOIN
    UGOVOR_KLIJENT_SPEDICIJA UKS ON P.IdPosiljke = UKS.POSILJKA_IdPosiljke
LEFT JOIN
    UGOVOR_PREVOZNIK_SPEDICIJA UPS ON P.IdPosiljke = UPS.POSILJKA_IdPosiljke;
select * from Pogled_Posiljka_i_Ugovori_SaCijenama;

CREATE VIEW Pogled_Zaposleni_Telefon AS
SELECT
    Z.JMB AS JMB_Zaposlenog,
    T.BrojTelefona
FROM
    ZAPOSLENI AS Z
JOIN
    Telefon AS T ON Z.JMB = T.ZAPOSLENI_JMB;
    SELECT * FROM Pogled_Zaposleni_Telefon;
    
    CREATE VIEW Pogled_Zaposleni_Telefon_SviElementi AS
SELECT
    ZAPOSLENI.JMB AS JMB_Zaposlenog,
    ZAPOSLENI.Ime,
    ZAPOSLENI.Prezime,
    ZAPOSLENI.AdresaStanovanja,
    ZAPOSLENI.Pozicija,
    Telefon.BrojTelefona
FROM
    ZAPOSLENI
JOIN
    Telefon ON ZAPOSLENI.JMB = Telefon.ZAPOSLENI_JMB;
        SELECT * FROM Pogled_Zaposleni_Telefon_SviElementi;


DELIMITER $$
CREATE PROCEDURE InsertIntoUGOVOR_KLIJENT_SPEDICIJA(
    IN p_DatumPotpisivanja DATE,
    IN p_DatumIsteka DATE,
    IN p_Cijena DECIMAL(9,2),
    IN p_DISPECER_ZAPOSLENI_JMB CHAR(13),
    IN p_KLIJENT_IdKlijenta INT,
    IN p_POSILJKA_IdPosiljke INT
)
BEGIN
    DECLARE ugovorId INT;

    INSERT INTO UGOVOR (DatumPotpisivanja, DatumIsteka, Cijena)
    VALUES (p_DatumPotpisivanja, p_DatumIsteka, p_Cijena);

    SET ugovorId = LAST_INSERT_ID();

    INSERT INTO UGOVOR_KLIJENT_SPEDICIJA
        (UGOVOR_IdUgovora, DISPECER_ZAPOSLENI_JMB, KLIJENT_IdKlijenta, POSILJKA_IdPosiljke)
    VALUES
        (ugovorId, p_DISPECER_ZAPOSLENI_JMB, p_KLIJENT_IdKlijenta, p_POSILJKA_IdPosiljke);
END$$
DELIMITER ;

 CALL InsertIntoUGOVOR_KLIJENT_SPEDICIJA('2024-09-09', '2024-10-10', 1000, '0112995106462',1,6);

DELIMITER $$
CREATE PROCEDURE InsertIntoUGOVOR_PREVOZNIK_SPEDICIJA(
    IN p_DatumPotpisivanja DATE,
    IN p_DatumIsteka DATE,
    IN p_Cijena DECIMAL(9,2),
    IN p_DISPECER_ZAPOSLENI_JMB CHAR(13),
    IN p_PREVOZNIK_IdPrevoznika INT,
    IN p_POSILJKA_IdPosiljke INT
)
BEGIN
    DECLARE ugovorId INT;

    INSERT INTO UGOVOR (DatumPotpisivanja, DatumIsteka, Cijena)
    VALUES (p_DatumPotpisivanja, p_DatumIsteka, p_Cijena);

    SET ugovorId = LAST_INSERT_ID();

    INSERT INTO UGOVOR_PREVOZNIK_SPEDICIJA
        (UGOVOR_IdUgovora, DISPECER_ZAPOSLENI_JMB, PREVOZNIK_IdPrevoznika, POSILJKA_IdPosiljke)
    VALUES
        (ugovorId, p_DISPECER_ZAPOSLENI_JMB, p_PREVOZNIK_IdPrevoznika, p_POSILJKA_IdPosiljke);
END$$
DELIMITER ;

CALL InsertIntoUGOVOR_PREVOZNIK_SPEDICIJA('2024-10-10', '2024-11-11', 850.00, '0112995106462', 1, 6);

DELIMITER $$
CREATE PROCEDURE InsertIntoZAPOSLENI_BROJTELEFONA(
    IN p_JMB CHAR(13),
    IN p_Ime VARCHAR(45),
    IN p_Prezime VARCHAR(45),
    IN p_AdresaStanovanja VARCHAR(45),
    IN p_Pozicija VARCHAR(45),
    IN p_BrojTelefona VARCHAR(20)
)
BEGIN
    INSERT INTO Zaposleni (JMB, Ime, Prezime, AdresaStanovanja, Pozicija)
    VALUES (p_JMB, p_Ime, p_Prezime, p_AdresaStanovanja, p_Pozicija);

    INSERT INTO Telefon (BrojTelefona, ZAPOSLENI_JMB)
    VALUES (p_BrojTelefona, p_JMB);
END$$
DELIMITER ;

CALL InsertIntoZAPOSLENI_BROJTELEFONA('1502994104646', 'Marija', 'Jovic', 'Banja Luka', 'Dispecer', '+38764708111');

DELIMITER $$
CREATE PROCEDURE ZaradaZaDatuPosiljku(IN posiljkaId INT, OUT zarada DECIMAL(9,2))
BEGIN
  DECLARE cijenaKlijent DECIMAL(9,2);
  DECLARE cijenaPrevoznik DECIMAL(9,2);

  SELECT U.Cijena INTO cijenaKlijent
  FROM UGOVOR_KLIJENT_SPEDICIJA AS UKS
  INNER JOIN UGOVOR AS U ON UKS.UGOVOR_IdUgovora = U.IdUgovora
  WHERE UKS.POSILJKA_IdPosiljke = posiljkaId;

  SELECT U.Cijena INTO cijenaPrevoznik
  FROM UGOVOR_PREVOZNIK_SPEDICIJA AS UPS
  INNER JOIN UGOVOR AS U ON UPS.UGOVOR_IdUgovora = U.IdUgovora
  WHERE UPS.POSILJKA_IdPosiljke = posiljkaId;

  SET zarada = cijenaKlijent - cijenaPrevoznik;
END$$

DELIMITER ;


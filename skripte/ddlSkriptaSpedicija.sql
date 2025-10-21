-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema Konceptualni_model_spedicija
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema Konceptualni_model_spedicija
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `Konceptualni_model_spedicija` DEFAULT CHARACTER SET utf8 COLLATE utf8_unicode_ci ;
USE `Konceptualni_model_spedicija` ;

-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`ZAPOSLENI`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`ZAPOSLENI` (
  `JMB` CHAR(13) NOT NULL,
  `Ime` VARCHAR(45) NOT NULL,
  `Prezime` VARCHAR(45) NOT NULL,
  `AdresaStanovanja` VARCHAR(45) NOT NULL,
  `Pozicija` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`JMB`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`Telefon`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`Telefon` (
  `BrojTelefona` VARCHAR(20) NOT NULL,
  `ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  PRIMARY KEY (`ZAPOSLENI_JMB`),
  UNIQUE INDEX `BrojTelefona_UNIQUE` (`BrojTelefona` ASC) VISIBLE,
  CONSTRAINT `fk_Telefon_ZAPOSLENI`
    FOREIGN KEY (`ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`ZAPOSLENI` (`JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`DISPECER`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`DISPECER` (
  `ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  PRIMARY KEY (`ZAPOSLENI_JMB`),
  INDEX `fk_DISPECER_ZAPOSLENI1_idx` (`ZAPOSLENI_JMB` ASC) VISIBLE,
  CONSTRAINT `fk_DISPECER_ZAPOSLENI1`
    FOREIGN KEY (`ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`ZAPOSLENI` (`JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`KLIJENT`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`KLIJENT` (
  `IdKlijenta` INT NOT NULL AUTO_INCREMENT,
  `Adresa` VARCHAR(45) NOT NULL,
  `BrojTelefona` VARCHAR(20) NOT NULL,
  `NazivFirmeKlijenta` VARCHAR(255) NOT NULL,
  `DISPECER_ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  PRIMARY KEY (`IdKlijenta`),
  INDEX `fk_KLIJENT_DISPECER1_idx` (`DISPECER_ZAPOSLENI_JMB` ASC) VISIBLE,
  UNIQUE INDEX `NazivFirmeKlijenta_UNIQUE` (`NazivFirmeKlijenta` ASC) VISIBLE,
  CONSTRAINT `fk_KLIJENT_DISPECER1`
    FOREIGN KEY (`DISPECER_ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`DISPECER` (`ZAPOSLENI_JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`SKLADISTE`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`SKLADISTE` (
  `IdSkladista` INT NOT NULL AUTO_INCREMENT,
  `KontaktTelefonSkladista` VARCHAR(45) NOT NULL,
  `AdresaSkladista` VARCHAR(255) NOT NULL,
  `KLIJENT_IdKlijenta` INT NOT NULL,
  PRIMARY KEY (`IdSkladista`),
  INDEX `fk_SKLADISTE_KLIJENT1_idx` (`KLIJENT_IdKlijenta` ASC) VISIBLE,
  CONSTRAINT `fk_SKLADISTE_KLIJENT1`
    FOREIGN KEY (`KLIJENT_IdKlijenta`)
    REFERENCES `Konceptualni_model_spedicija`.`KLIJENT` (`IdKlijenta`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`POSILJKA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`POSILJKA` (
  `IdPosiljke` INT NOT NULL AUTO_INCREMENT,
  `SifraPosiljke` VARCHAR(45) NOT NULL,
  `Tezina(kg)` DECIMAL(8,2) NOT NULL,
  `Zapremina(m^3)` DECIMAL(5,2) NOT NULL,
  `DatumSlanja` DATE NOT NULL,
  `DatumIsporuke` DATE NOT NULL,
  `VrstaRobe` VARCHAR(45) NOT NULL,
  `UsloviTransporta` VARCHAR(45) NOT NULL,
  `Stanje` ENUM('ceka_slanje', 'salje_se', 'poslato') NOT NULL,
  `Odrediste` VARCHAR(50) NOT NULL,
  `SKLADISTE_IdSkladista` INT NOT NULL,
  PRIMARY KEY (`IdPosiljke`),
  INDEX `fk_POSILJKA_SKLADISTE1_idx` (`SKLADISTE_IdSkladista` ASC) VISIBLE,
  UNIQUE INDEX `SifraPosiljke_UNIQUE` (`SifraPosiljke` ASC) VISIBLE,
  CONSTRAINT `fk_POSILJKA_SKLADISTE1`
    FOREIGN KEY (`SKLADISTE_IdSkladista`)
    REFERENCES `Konceptualni_model_spedicija`.`SKLADISTE` (`IdSkladista`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`UGOVOR`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`UGOVOR` (
  `IdUgovora` INT NOT NULL AUTO_INCREMENT,
  `DatumPotpisivanja` DATE NOT NULL,
  `DatumIsteka` DATE NOT NULL,
  `Cijena` DECIMAL(9,2) NOT NULL,
  PRIMARY KEY (`IdUgovora`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`UGOVOR_KLIJENT_SPEDICIJA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`UGOVOR_KLIJENT_SPEDICIJA` (
  `UGOVOR_IdUgovora` INT NOT NULL AUTO_INCREMENT,
  `DISPECER_ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  `KLIJENT_IdKlijenta` INT NOT NULL,
  `POSILJKA_IdPosiljke` INT NOT NULL,
  PRIMARY KEY (`UGOVOR_IdUgovora`),
  INDEX `fk_UGOVOR_KLIJENT_SPEDICIJA_UGOVOR1_idx` (`UGOVOR_IdUgovora` ASC) VISIBLE,
  INDEX `fk_UGOVOR_KLIJENT_SPEDICIJA_DISPECER1_idx` (`DISPECER_ZAPOSLENI_JMB` ASC) VISIBLE,
  INDEX `fk_UGOVOR_KLIJENT_SPEDICIJA_KLIJENT1_idx` (`KLIJENT_IdKlijenta` ASC) VISIBLE,
  INDEX `fk_UGOVOR_KLIJENT_SPEDICIJA_POSILJKA1_idx` (`POSILJKA_IdPosiljke` ASC) VISIBLE,
  CONSTRAINT `fk_UGOVOR_KLIJENT_SPEDICIJA_UGOVOR1`
    FOREIGN KEY (`UGOVOR_IdUgovora`)
    REFERENCES `Konceptualni_model_spedicija`.`UGOVOR` (`IdUgovora`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_UGOVOR_KLIJENT_SPEDICIJA_DISPECER1`
    FOREIGN KEY (`DISPECER_ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`DISPECER` (`ZAPOSLENI_JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_UGOVOR_KLIJENT_SPEDICIJA_KLIJENT1`
    FOREIGN KEY (`KLIJENT_IdKlijenta`)
    REFERENCES `Konceptualni_model_spedicija`.`KLIJENT` (`IdKlijenta`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_UGOVOR_KLIJENT_SPEDICIJA_POSILJKA1`
    FOREIGN KEY (`POSILJKA_IdPosiljke`)
    REFERENCES `Konceptualni_model_spedicija`.`POSILJKA` (`IdPosiljke`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`PREVOZNIK`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`PREVOZNIK` (
  `IdPrevoznika` INT NOT NULL AUTO_INCREMENT,
  `NazivPrevoznika` VARCHAR(255) NOT NULL,
  `BrojTelefona` VARCHAR(20) NOT NULL,
  `AdresaPrevoznika` VARCHAR(45) NOT NULL,
  `DISPECER_ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  PRIMARY KEY (`IdPrevoznika`),
  INDEX `fk_PREVOZNIK_DISPECER1_idx` (`DISPECER_ZAPOSLENI_JMB` ASC) VISIBLE,
  UNIQUE INDEX `NazivPrevoznika_UNIQUE` (`NazivPrevoznika` ASC) VISIBLE,
  CONSTRAINT `fk_PREVOZNIK_DISPECER1`
    FOREIGN KEY (`DISPECER_ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`DISPECER` (`ZAPOSLENI_JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`UGOVOR_PREVOZNIK_SPEDICIJA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`UGOVOR_PREVOZNIK_SPEDICIJA` (
  `UGOVOR_IdUgovora` INT NOT NULL AUTO_INCREMENT,
  `DISPECER_ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  `PREVOZNIK_IdPrevoznika` INT NOT NULL,
  `POSILJKA_IdPosiljke` INT NOT NULL,
  PRIMARY KEY (`UGOVOR_IdUgovora`),
  INDEX `fk_UGOVOR_PREVOZNIK_SPEDICIJA_UGOVOR1_idx` (`UGOVOR_IdUgovora` ASC) VISIBLE,
  INDEX `fk_UGOVOR_PREVOZNIK_SPEDICIJA_DISPECER1_idx` (`DISPECER_ZAPOSLENI_JMB` ASC) VISIBLE,
  INDEX `fk_UGOVOR_PREVOZNIK_SPEDICIJA_PREVOZNIK1_idx` (`PREVOZNIK_IdPrevoznika` ASC) VISIBLE,
  INDEX `fk_UGOVOR_PREVOZNIK_SPEDICIJA_POSILJKA1_idx` (`POSILJKA_IdPosiljke` ASC) VISIBLE,
  CONSTRAINT `fk_UGOVOR_PREVOZNIK_SPEDICIJA_UGOVOR1`
    FOREIGN KEY (`UGOVOR_IdUgovora`)
    REFERENCES `Konceptualni_model_spedicija`.`UGOVOR` (`IdUgovora`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_UGOVOR_PREVOZNIK_SPEDICIJA_DISPECER1`
    FOREIGN KEY (`DISPECER_ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`DISPECER` (`ZAPOSLENI_JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_UGOVOR_PREVOZNIK_SPEDICIJA_PREVOZNIK1`
    FOREIGN KEY (`PREVOZNIK_IdPrevoznika`)
    REFERENCES `Konceptualni_model_spedicija`.`PREVOZNIK` (`IdPrevoznika`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_UGOVOR_PREVOZNIK_SPEDICIJA_POSILJKA1`
    FOREIGN KEY (`POSILJKA_IdPosiljke`)
    REFERENCES `Konceptualni_model_spedicija`.`POSILJKA` (`IdPosiljke`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`FAKTURA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`FAKTURA` (
  `IdFakture` INT NOT NULL AUTO_INCREMENT,
  `Naslov` VARCHAR(45) NULL,
  PRIMARY KEY (`IdFakture`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`FAKTURA_D`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`FAKTURA_D` (
  `IsplataDispeceru` DECIMAL(9,2) NOT NULL,
  `IsplacenoDispeceru` TINYINT NOT NULL,
  `DISPECER_ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  `FAKTURA_IdFakture` INT NOT NULL,
  `KLIJENT_IdKlijenta` INT NOT NULL,
  INDEX `fk_FAKTURA_D_DISPECER1_idx` (`DISPECER_ZAPOSLENI_JMB` ASC) VISIBLE,
  PRIMARY KEY (`FAKTURA_IdFakture`),
  INDEX `fk_FAKTURA_D_KLIJENT1_idx` (`KLIJENT_IdKlijenta` ASC) VISIBLE,
  CONSTRAINT `fk_FAKTURA_D_DISPECER1`
    FOREIGN KEY (`DISPECER_ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`DISPECER` (`ZAPOSLENI_JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_FAKTURA_D_FAKTURA1`
    FOREIGN KEY (`FAKTURA_IdFakture`)
    REFERENCES `Konceptualni_model_spedicija`.`FAKTURA` (`IdFakture`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_FAKTURA_D_KLIJENT1`
    FOREIGN KEY (`KLIJENT_IdKlijenta`)
    REFERENCES `Konceptualni_model_spedicija`.`KLIJENT` (`IdKlijenta`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`FAKTURA_P`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`FAKTURA_P` (
  `IsplataPrevozniku` DECIMAL(9,2) NOT NULL,
  `IsplacenoPrevozniku` TINYINT NOT NULL,
  `DISPECER_ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  `FAKTURA_IdFakture` INT NOT NULL,
  `PREVOZNIK_IdPrevoznika` INT NOT NULL,
  INDEX `fk_FAKTURA_P_DISPECER1_idx` (`DISPECER_ZAPOSLENI_JMB` ASC) VISIBLE,
  PRIMARY KEY (`FAKTURA_IdFakture`),
  INDEX `fk_FAKTURA_P_PREVOZNIK1_idx` (`PREVOZNIK_IdPrevoznika` ASC) VISIBLE,
  CONSTRAINT `fk_FAKTURA_P_DISPECER1`
    FOREIGN KEY (`DISPECER_ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`DISPECER` (`ZAPOSLENI_JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_FAKTURA_P_FAKTURA1`
    FOREIGN KEY (`FAKTURA_IdFakture`)
    REFERENCES `Konceptualni_model_spedicija`.`FAKTURA` (`IdFakture`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_FAKTURA_P_PREVOZNIK1`
    FOREIGN KEY (`PREVOZNIK_IdPrevoznika`)
    REFERENCES `Konceptualni_model_spedicija`.`PREVOZNIK` (`IdPrevoznika`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Konceptualni_model_spedicija`.`CMR`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Konceptualni_model_spedicija`.`CMR` (
  `IdCMR` INT NOT NULL AUTO_INCREMENT,
  `StatusPreuzimanjaPosiljke` TINYINT NOT NULL,
  `DISPECER_ZAPOSLENI_JMB` CHAR(13) NOT NULL,
  `KLIJENT_IdKlijenta` INT NOT NULL,
  `PREVOZNIK_IdPrevoznika` INT NOT NULL,
  PRIMARY KEY (`IdCMR`),
  INDEX `fk_CMR_DISPECER1_idx` (`DISPECER_ZAPOSLENI_JMB` ASC) VISIBLE,
  INDEX `fk_CMR_KLIJENT1_idx` (`KLIJENT_IdKlijenta` ASC) VISIBLE,
  INDEX `fk_CMR_PREVOZNIK1_idx` (`PREVOZNIK_IdPrevoznika` ASC) VISIBLE,
  CONSTRAINT `fk_CMR_DISPECER1`
    FOREIGN KEY (`DISPECER_ZAPOSLENI_JMB`)
    REFERENCES `Konceptualni_model_spedicija`.`DISPECER` (`ZAPOSLENI_JMB`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_CMR_KLIJENT1`
    FOREIGN KEY (`KLIJENT_IdKlijenta`)
    REFERENCES `Konceptualni_model_spedicija`.`KLIJENT` (`IdKlijenta`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_CMR_PREVOZNIK1`
    FOREIGN KEY (`PREVOZNIK_IdPrevoznika`)
    REFERENCES `Konceptualni_model_spedicija`.`PREVOZNIK` (`IdPrevoznika`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

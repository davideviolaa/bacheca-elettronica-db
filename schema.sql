DROP SCHEMA IF EXISTS `bacheca_elettronica` ;
CREATE SCHEMA `bacheca_elettronica` ;

-- --------------------------------
-- TABLES
-- --------------------------------

DROP TABLE IF EXISTS `bacheca_elettronica`.`Utente` ;
CREATE TABLE `bacheca_elettronica`.`Utente` (
  `Username` VARCHAR(45) NOT NULL,
  `Nome` VARCHAR(45) NOT NULL,
  `Cognome` VARCHAR(45) NOT NULL,
  `DataNascita` DATE NOT NULL,
  `ViaResidenza` VARCHAR(45) NOT NULL,
  `NumResidenza` VARCHAR(10) NOT NULL,
  `CittaResidenza` VARCHAR(45) NOT NULL,
  `CAPResidenza` VARCHAR(10) NOT NULL,
  `ViaFatturazione` VARCHAR(45) NULL,
  `NumFatturazione` VARCHAR(10) NULL,
  `CittaFatturazione` VARCHAR(45) NULL,
  `CAPFatturazione` VARCHAR(10) NULL,
  PRIMARY KEY (`Username`))
ENGINE = InnoDB;

DROP TABLE IF EXISTS `bacheca_elettronica`.`Recapito` ;
CREATE TABLE `bacheca_elettronica`.`Recapito` (
  `Utente` VARCHAR(45) NOT NULL,
  `Tipo` ENUM('numero di telefono', 'email') NOT NULL,
  `Valore` VARCHAR(100) NOT NULL,
  `Preferito` TINYINT NOT NULL,
  PRIMARY KEY (`Utente`, `Valore`),
  CONSTRAINT `fk_Recapito_Utente_idx`
    FOREIGN KEY (`Utente`)
    REFERENCES `bacheca_elettronica`.`Utente` (`Username`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

DROP TABLE IF EXISTS `bacheca_elettronica`.`Categoria` ;
CREATE TABLE `bacheca_elettronica`.`Categoria` (
  `NomeCategoria` VARCHAR(45) NOT NULL,
  `CategoriaPadre` VARCHAR(45) NULL,
  PRIMARY KEY (`NomeCategoria`),
  INDEX `fk_Categoria_Padre_idx` (`CategoriaPadre` ASC) VISIBLE,
  CONSTRAINT `fk_Categoria_Padre`
    FOREIGN KEY (`CategoriaPadre`)
    REFERENCES `bacheca_elettronica`.`Categoria` (`NomeCategoria`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

DROP TABLE IF EXISTS `bacheca_elettronica`.`Annuncio` ;
CREATE TABLE `bacheca_elettronica`.`Annuncio` (
  `CodiceAnnuncio` INT NOT NULL AUTO_INCREMENT,
  `Descrizione` TEXT NOT NULL,
  `Venduto` TINYINT NOT NULL,
  `Autore` VARCHAR(45) NOT NULL,
  `Categoria` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`CodiceAnnuncio`),
  INDEX `fk_Annuncio_Autore_idx` (`Autore` ASC) VISIBLE,
  INDEX `fk_Annuncio_Categoria_idx` (`Categoria` ASC) INVISIBLE,
  INDEX `idx_annuncio_categoria_venduto` (`Categoria` ASC, `Venduto` ASC) VISIBLE,
  INDEX `idx_annuncio_autore_venduto` (`Autore` ASC, `Venduto` ASC) VISIBLE,
  CONSTRAINT `fk_Annuncio_Autore`
    FOREIGN KEY (`Autore`)
    REFERENCES `bacheca_elettronica`.`Utente` (`Username`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Annuncio_Categoria`
    FOREIGN KEY (`Categoria`)
    REFERENCES `bacheca_elettronica`.`Categoria` (`NomeCategoria`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

DROP TABLE IF EXISTS `bacheca_elettronica`.`Messaggio_Privato` ;
CREATE TABLE `bacheca_elettronica`.`Messaggio_Privato` (
  `IDMessaggio` INT NOT NULL AUTO_INCREMENT,
  `Testo` TEXT NOT NULL,
  `Mittente` VARCHAR(45) NOT NULL,
  `Destinatario` VARCHAR(45) NOT NULL,
  `Annuncio` INT NOT NULL,
  PRIMARY KEY (`IDMessaggio`),
  INDEX `fk_Messaggio_Mittente_idx` (`Mittente` ASC) VISIBLE,
  INDEX `fk_Messaggio_Destinatario_idx` (`Destinatario` ASC) VISIBLE,
  INDEX `fk_Messaggio_Annuncio_idx` (`Annuncio` ASC) VISIBLE,
  CONSTRAINT `fk_Messaggio_Mittente`
    FOREIGN KEY (`Mittente`)
    REFERENCES `bacheca_elettronica`.`Utente` (`Username`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Messaggio_Destinatario`
    FOREIGN KEY (`Destinatario`)
    REFERENCES `bacheca_elettronica`.`Utente` (`Username`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Messaggio_Annuncio`
    FOREIGN KEY (`Annuncio`)
    REFERENCES `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

DROP TABLE IF EXISTS `bacheca_elettronica`.`Commento_Pubblico` ;
CREATE TABLE `bacheca_elettronica`.`Commento_Pubblico` (
  `IDCommento` INT NOT NULL AUTO_INCREMENT,
  `Testo` TEXT NOT NULL,
  `Autore` VARCHAR(45) NOT NULL,
  `Annuncio` INT NOT NULL,
  PRIMARY KEY (`IDCommento`),
  INDEX `fk_Commento_Autore_idx` (`Autore` ASC) VISIBLE,
  INDEX `fk_Commento_Annuncio_idx` (`Annuncio` ASC) VISIBLE,
  CONSTRAINT `fk_Commento_Autore`
    FOREIGN KEY (`Autore`)
    REFERENCES `bacheca_elettronica`.`Utente` (`Username`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Commento_Annuncio`
    FOREIGN KEY (`Annuncio`)
    REFERENCES `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

DROP TABLE IF EXISTS `bacheca_elettronica`.`Segue` ;
CREATE TABLE `bacheca_elettronica`.`Segue` (
  `Utente` VARCHAR(45) NOT NULL,
  `Annuncio` INT NOT NULL,
  PRIMARY KEY (`Utente`, `Annuncio`),
  INDEX `fk_Utente_Annuncio_idx` (`Annuncio` ASC) VISIBLE,
  CONSTRAINT `fk_Segue_Utente`
    FOREIGN KEY (`Utente`)
    REFERENCES `bacheca_elettronica`.`Utente` (`Username`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Utente_Annuncio`
    FOREIGN KEY (`Annuncio`)
    REFERENCES `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

DROP TABLE IF EXISTS `bacheca_elettronica`.`Credenziali` ;
CREATE TABLE `bacheca_elettronica`.`Credenziali` (
  `Username` VARCHAR(45) NOT NULL,
  `Password` CHAR(64) NOT NULL,
  `Ruolo` ENUM('utente', 'gestore') NOT NULL,
  PRIMARY KEY (`Username`))
ENGINE = InnoDB;

-- -----------------------------------------------------
-- PROCEDURES
-- -----------------------------------------------------

DELIMITER $$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`ricerca_annunci_categoria` $$
CREATE PROCEDURE `bacheca_elettronica`.`ricerca_annunci_categoria` (
	in var_categoria varchar(45)
)
BEGIN
	declare var_esiste int default 0;
	declare exit handler for sqlexception
	begin
		rollback;
		resignal;
	end;
	set transaction isolation level repeatable read;
	set transaction read only;
	start transaction;

	select count(*) into var_esiste
	from `Categoria`
	where `NomeCategoria` = var_categoria;

	if var_esiste = 0 then
		signal sqlstate '45000'
			set message_text = 'La categoria selezionata non esiste';
	end if;

	with recursive `AlberoCategorie` as (
		select `NomeCategoria`
		from `Categoria`
		where `NomeCategoria` = var_categoria
		union all
		select c.`NomeCategoria`
		from `Categoria` c
		inner join `AlberoCategorie` ac
			on c.`CategoriaPadre` = ac.`NomeCategoria`
	)
	select
		a.`CodiceAnnuncio`,
		a.`Descrizione`,
		a.`Autore`,
		a.`Categoria`
	from `Annuncio` a
	inner join `AlberoCategorie` ac
		on a.`Categoria` = ac.`NomeCategoria`
	where a.`Venduto` = 0
	order by a.`CodiceAnnuncio` asc;

	with recursive `AlberoCategorie` as (
		select `NomeCategoria`
		from `Categoria`
		where `NomeCategoria` = var_categoria
		union all
		select c.`NomeCategoria`
		from `Categoria` c
		inner join `AlberoCategorie` ac
			on c.`CategoriaPadre` = ac.`NomeCategoria`
	)
	select
		cp.`IDCommento`,
		cp.`Annuncio`,
		cp.`Autore`,
		cp.`Testo`
	from `Commento_Pubblico` cp
	inner join `Annuncio` a
		on cp.`Annuncio` = a.`CodiceAnnuncio`
	inner join `AlberoCategorie` ac
		on a.`Categoria` = ac.`NomeCategoria`
	where a.`Venduto` = 0
	order by cp.`Annuncio` asc, cp.`IDCommento` asc;

	commit;
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`inserisci_annuncio` $$
CREATE PROCEDURE `bacheca_elettronica`.`inserisci_annuncio` (
	in var_autore varchar(45),
	in var_categoria varchar(45),
	in var_descrizione text,
	out var_codiceAnnuncio int
)
BEGIN
	insert into `Annuncio` (`Descrizione`, `Venduto`, `Autore`, `Categoria`)
	values (var_descrizione, 0, var_autore, var_categoria);
	set var_codiceAnnuncio = last_insert_id();
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`invia_messaggio_privato` $$
CREATE PROCEDURE `bacheca_elettronica`.`invia_messaggio_privato` (
	in var_mittente varchar(45),
	in var_destinatario varchar(45),
	in var_annuncio int,
	in var_testo text,
	out var_idMessaggio int
)
BEGIN
	insert into `Messaggio_Privato` (`Testo`, `Mittente`, `Destinatario`, `Annuncio`)
	values (var_testo, var_mittente, var_destinatario, var_annuncio);
	set var_idMessaggio = last_insert_id();
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`inserisci_commento_pubblico` $$
CREATE PROCEDURE `bacheca_elettronica`.`inserisci_commento_pubblico` (
	in var_autore varchar(45),
	in var_annuncio int,
	in var_testo text,
	out var_idCommento int
)
BEGIN
	declare exit handler for sqlexception
	begin
		rollback;
		resignal;
	end;
	set transaction isolation level serializable;
	start transaction;
	insert into `Commento_Pubblico` (`Testo`, `Autore`, `Annuncio`)
	values (var_testo, var_autore, var_annuncio);
	set var_idCommento = last_insert_id();
	select
		s.`Utente` as `UtenteDaNotificare`,
		r.`Tipo` as `TipoRecapitoPreferito`,
		r.`Valore` as `ValoreRecapitoPreferito`
	from `Segue` s
	inner join `Recapito` r
		on s.`Utente` = r.`Utente`
	   and r.`Preferito` = 1
	where s.`Annuncio` = var_annuncio
	  and s.`Utente` <> var_autore;
	commit;
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`contrassegna_venduto` $$
CREATE PROCEDURE `bacheca_elettronica`.`contrassegna_venduto` (
    in var_codiceAnnuncio int,
    in var_utenteRichiedente varchar(45)
)
BEGIN
    declare var_autore varchar(45) default null;
    declare var_venduto tinyint default null;
    declare continue handler for not found set var_autore = null;
    declare exit handler for sqlexception
    begin
        rollback;
        resignal;
    end;

    set transaction isolation level serializable;
    start transaction;

    select `Autore`, `Venduto`
    into var_autore, var_venduto
    from `Annuncio`
    where `CodiceAnnuncio` = var_codiceAnnuncio
    for update;

    if var_autore is null then
        signal sqlstate '45000'
            set message_text = 'Annuncio inesistente';
    end if;

    if var_autore <> var_utenteRichiedente then
        signal sqlstate '45000'
            set message_text = 'Solo l''autore dell''annuncio può contrassegnarlo come venduto';
    end if;

    if var_venduto = 1 then
        signal sqlstate '45000'
            set message_text = 'L''annuncio risulta già contrassegnato come venduto';
    end if;

    update `Annuncio`
    set `Venduto` = 1
    where `CodiceAnnuncio` = var_codiceAnnuncio;

    select
        s.`Utente` as `UtenteDaNotificare`,
        r.`Tipo` as `TipoRecapitoPreferito`,
        r.`Valore` as `ValoreRecapitoPreferito`
    from `Segue` s
    inner join `Recapito` r
        on s.`Utente` = r.`Utente`
       and r.`Preferito` = 1
    where s.`Annuncio` = var_codiceAnnuncio;

    commit;
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`registra_utente` $$
CREATE PROCEDURE `bacheca_elettronica`.`registra_utente` (
	in var_username varchar(45),
	in var_password varchar(255),
	in var_nome varchar(45),
	in var_cognome varchar(45),
	in var_dataNascita date,
	in var_viaResidenza varchar(45),
	in var_numResidenza varchar(10),
	in var_cittaResidenza varchar(45),
	in var_capResidenza varchar(10),
	in var_viaFatturazione varchar(45),
	in var_numFatturazione varchar(10),
	in var_cittaFatturazione varchar(45),
	in var_capFatturazione varchar(10),
	in var_tipoRecapito enum('numero di telefono', 'email'),
	in var_valoreRecapito varchar(100),
	in var_recapitiAggiuntivi json
)
BEGIN
	declare exit handler for sqlexception
	begin
		rollback;
		resignal;
	end;
	set transaction isolation level serializable;
	start transaction;

	insert into `Credenziali` (`Username`, `Password`, `Ruolo`)
	values (var_username, sha2(var_password, 256), 'utente');

	insert into `Utente` (
		`Username`, `Nome`, `Cognome`, `DataNascita`,
		`ViaResidenza`, `NumResidenza`, `CittaResidenza`, `CAPResidenza`,
		`ViaFatturazione`, `NumFatturazione`, `CittaFatturazione`, `CAPFatturazione`
	)
	values (
		var_username, var_nome, var_cognome, var_dataNascita,
		var_viaResidenza, var_numResidenza, var_cittaResidenza, var_capResidenza,
		var_viaFatturazione, var_numFatturazione, var_cittaFatturazione, var_capFatturazione
	);

	insert into `Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`)
	values (var_username, var_tipoRecapito, var_valoreRecapito, 1);

	if var_recapitiAggiuntivi is not null and json_length(var_recapitiAggiuntivi) > 0 then
		insert into `Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`)
		select
			var_username,
			jt.`tipo`,
			jt.`valore`,
			0
		from json_table(
			var_recapitiAggiuntivi,
			'$[*]' columns (
				`tipo` varchar(30) path '$.tipo',
				`valore` varchar(100) path '$.valore'
			)
		) as jt;
	end if;

	commit;
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`segui_annuncio` $$
CREATE PROCEDURE `bacheca_elettronica`.`segui_annuncio` (
	in var_utente varchar(45),
	in var_annuncio int
)
BEGIN
	declare exit handler for sqlexception
	begin
		rollback;
		resignal;
	end;
	set transaction isolation level serializable;
	start transaction;
	insert into `Segue` (`Utente`, `Annuncio`)
	values (var_utente, var_annuncio);
	commit;
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`leggi_messaggi_utente` $$
CREATE PROCEDURE `bacheca_elettronica`.`leggi_messaggi_utente` (
	in var_utente varchar(45)
)
BEGIN
	declare var_esiste int default 0;
	declare exit handler for sqlexception
	begin
		rollback;
		resignal;
	end;
	set transaction isolation level read committed;
	set transaction read only;
	start transaction;

	select count(*) into var_esiste
	from `Utente`
	where `Username` = var_utente;

	if var_esiste = 0 then
		signal sqlstate '45000'
			set message_text = 'L''utente selezionato non esiste';
	end if;

	(
		select
			mp.`IDMessaggio`,
			'inviato' as `Direzione`,
			mp.`Mittente`,
			mp.`Destinatario`,
			mp.`Testo`,
			a.`CodiceAnnuncio`,
			a.`Descrizione` as `DescrizioneAnnuncio`,
			a.`Venduto` as `AnnuncioVenduto`
		from `Messaggio_Privato` mp
		inner join `Annuncio` a
			on mp.`Annuncio` = a.`CodiceAnnuncio`
		where mp.`Mittente` = var_utente
	)
	union all
	(
		select
			mp.`IDMessaggio`,
			'ricevuto' as `Direzione`,
			mp.`Mittente`,
			mp.`Destinatario`,
			mp.`Testo`,
			a.`CodiceAnnuncio`,
			a.`Descrizione` as `DescrizioneAnnuncio`,
			a.`Venduto` as `AnnuncioVenduto`
		from `Messaggio_Privato` mp
		inner join `Annuncio` a
			on mp.`Annuncio` = a.`CodiceAnnuncio`
		where mp.`Destinatario` = var_utente
	)
	order by `IDMessaggio` asc;

	commit;
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`report_vendite_utenti` $$
CREATE PROCEDURE `bacheca_elettronica`.`report_vendite_utenti` ()
BEGIN
	declare exit handler for sqlexception
	begin
		rollback;
		resignal;
	end;
	set transaction isolation level read committed;
	set transaction read only;
	start transaction;
	select
		u.`Username`,
		u.`Nome`,
		u.`Cognome`,
		count(a.`CodiceAnnuncio`) as `AnnunciTotali`,
		coalesce(sum(a.`Venduto`), 0) as `AnnunciVenduti`,
		case
			when count(a.`CodiceAnnuncio`) > 0
				then round((sum(a.`Venduto`) / count(a.`CodiceAnnuncio`)) * 100, 2)
			else 0.00
		end as `PercentualeVenduti`
	from `Utente` u
	left join `Annuncio` a
		on u.`Username` = a.`Autore`
	group by u.`Username`, u.`Nome`, u.`Cognome`
	order by `PercentualeVenduti` desc, `AnnunciTotali` desc;
	commit;
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`inserisci_categoria` $$
CREATE PROCEDURE `bacheca_elettronica`.`inserisci_categoria` (
	in var_nomeCategoria varchar(45),
	in var_categoriaPadre varchar(45)
)
BEGIN
	insert into `Categoria` (`NomeCategoria`, `CategoriaPadre`)
	values (var_nomeCategoria, var_categoriaPadre);
END$$

DROP PROCEDURE IF EXISTS `bacheca_elettronica`.`login` $$
CREATE PROCEDURE `bacheca_elettronica`.`login` (
    in var_username varchar(45),
    in var_pass varchar(255),
    out var_role int
)
BEGIN
    declare var_user_role enum('utente', 'gestore') default null;
    declare continue handler for not found set var_user_role = null;

    select `Ruolo` into var_user_role
    from `Credenziali`
    where `Username` = var_username
      and `Password` = sha2(var_pass, 256);

    if var_user_role = 'gestore' then
        set var_role = 1;
    elseif var_user_role = 'utente' then
        set var_role = 2;
    else
        set var_role = 3;
    end if;
END$$

-- -----------------------------------------------------
-- Trigger per regole aziendali
-- -----------------------------------------------------

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Utente_Insert` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Utente_Insert` BEFORE INSERT ON `bacheca_elettronica`.`Utente`
FOR EACH ROW
BEGIN
	if not (
		(NEW.`ViaFatturazione` is null and NEW.`NumFatturazione` is null and NEW.`CittaFatturazione` is null and NEW.`CAPFatturazione` is null)
		or
		(NEW.`ViaFatturazione` is not null and NEW.`NumFatturazione` is not null and NEW.`CittaFatturazione` is not null and NEW.`CAPFatturazione` is not null)
	) then
		signal sqlstate '45000' set message_text = 'Indirizzo di fatturazione incompleto: valorizzare tutti i campi o lasciarli tutti nulli';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Utente_Update` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Utente_Update` BEFORE UPDATE ON `bacheca_elettronica`.`Utente`
FOR EACH ROW
BEGIN
	if not (
		(NEW.`ViaFatturazione` is null and NEW.`NumFatturazione` is null and NEW.`CittaFatturazione` is null and NEW.`CAPFatturazione` is null)
		or
		(NEW.`ViaFatturazione` is not null and NEW.`NumFatturazione` is not null and NEW.`CittaFatturazione` is not null and NEW.`CAPFatturazione` is not null)
	) then
		signal sqlstate '45000' set message_text = 'Indirizzo di fatturazione incompleto: valorizzare tutti i campi o lasciarli tutti nulli';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Recapito_Insert` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Recapito_Insert` BEFORE INSERT ON `bacheca_elettronica`.`Recapito`
FOR EACH ROW
BEGIN
    declare var_preferitiEsistenti int;
    declare var_num varchar(100);
    if NEW.`Preferito` is null or NEW.`Preferito` not in (0, 1) then
        signal sqlstate '45000' set message_text = 'Valore non valido per l''attributo Preferito';
    end if;
    if NEW.`Tipo` = 'email' and (
        NEW.`Valore` not like '%_@_%._%'
        or NEW.`Valore` like '.%'
        or NEW.`Valore` like '%@%@%'
        or NEW.`Valore` like '% %'
        or NEW.`Valore` like '%.@%'
        or NEW.`Valore` like '%@.%'
        or NEW.`Valore` like '%..%'
        or char_length(substring_index(NEW.`Valore`, '.', -1)) < 2
    ) then
        signal sqlstate '45000' set message_text = 'Formato indirizzo email non valido';
    end if;
    if NEW.`Tipo` = 'numero di telefono' then
        set var_num = if(left(NEW.`Valore`, 1) = '+', substring(NEW.`Valore`, 2), NEW.`Valore`);
        if char_length(var_num) not between 6 and 15 or var_num not regexp '^[0-9]+$' then
            signal sqlstate '45000' set message_text = 'Formato numero di telefono non valido';
        end if;
    end if;
    select count(*) into var_preferitiEsistenti
    from `Recapito`
    where `Recapito`.`Utente` = NEW.`Utente`
      and `Recapito`.`Preferito` = 1;
    if NEW.`Preferito` = 1 and var_preferitiEsistenti >= 1 then
        signal sqlstate '45000' set message_text = 'L''utente possiede già un recapito preferito';
    end if;
    if NEW.`Preferito` = 0 and var_preferitiEsistenti = 0 then
        signal sqlstate '45000' set message_text = 'L''utente deve avere almeno un recapito preferito';
    end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Recapito_Update` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Recapito_Update` BEFORE UPDATE ON `bacheca_elettronica`.`Recapito`
FOR EACH ROW
BEGIN
    declare var_altriPreferiti int;
    declare var_num varchar(100);
    if NEW.`Utente` <> OLD.`Utente` then
        signal sqlstate '45000' set message_text = 'Non è consentito modificare il proprietario di un recapito';
    end if;
    if NEW.`Preferito` is null or NEW.`Preferito` not in (0, 1) then
        signal sqlstate '45000' set message_text = 'Valore non valido per l''attributo Preferito';
    end if;
    if NEW.`Tipo` = 'email' and (
        NEW.`Valore` not like '%_@_%._%'
        or NEW.`Valore` like '.%'
        or NEW.`Valore` like '%@%@%'
        or NEW.`Valore` like '% %'
        or NEW.`Valore` like '%.@%'
        or NEW.`Valore` like '%@.%'
        or NEW.`Valore` like '%..%'
        or char_length(substring_index(NEW.`Valore`, '.', -1)) < 2
    ) then
        signal sqlstate '45000' set message_text = 'Formato indirizzo email non valido';
    end if;
    if NEW.`Tipo` = 'numero di telefono' then
        set var_num = if(left(NEW.`Valore`, 1) = '+', substring(NEW.`Valore`, 2), NEW.`Valore`);
        if char_length(var_num) not between 6 and 15 or var_num not regexp '^[0-9]+$' then
            signal sqlstate '45000' set message_text = 'Formato numero di telefono non valido';
        end if;
    end if;
    select count(*) into var_altriPreferiti
    from `Recapito`
    where `Recapito`.`Utente` = NEW.`Utente`
      and `Recapito`.`Preferito` = 1
      and `Recapito`.`Valore` <> OLD.`Valore`;
    if NEW.`Preferito` = 1 and var_altriPreferiti >= 1 then
        signal sqlstate '45000' set message_text = 'L''utente possiede già un recapito preferito';
    end if;
    if OLD.`Preferito` = 1 and NEW.`Preferito` = 0 and var_altriPreferiti = 0 then
        signal sqlstate '45000' set message_text = 'L''utente deve mantenere almeno un recapito preferito';
    end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Recapito_Delete` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Recapito_Delete` BEFORE DELETE ON `bacheca_elettronica`.`Recapito`
FOR EACH ROW
BEGIN
	if OLD.`Preferito` = 1 then
		signal sqlstate '45000' set message_text = 'Impossibile eliminare il recapito preferito dell''utente';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Categoria_Insert` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Categoria_Insert` BEFORE INSERT ON `bacheca_elettronica`.`Categoria`
FOR EACH ROW
BEGIN
	if NEW.`CategoriaPadre` is not null and NEW.`CategoriaPadre` = NEW.`NomeCategoria` then
		signal sqlstate '45000' set message_text = 'Una categoria non può essere sottocategoria di sé stessa';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Categoria_Update` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Categoria_Update` BEFORE UPDATE ON `bacheca_elettronica`.`Categoria`
FOR EACH ROW
BEGIN
	declare var_corrente varchar(45);
	declare continue handler for not found set var_corrente = null;
	set var_corrente = NEW.`CategoriaPadre`;
	while var_corrente is not null do
		if var_corrente = NEW.`NomeCategoria` then
			signal sqlstate '45000' set message_text = 'Ciclo rilevato nella gerarchia delle categorie';
		end if;
		select `Categoria`.`CategoriaPadre` into var_corrente
		from `Categoria`
		where `Categoria`.`NomeCategoria` = var_corrente;
	end while;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Annuncio_Insert` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Annuncio_Insert` BEFORE INSERT ON `bacheca_elettronica`.`Annuncio`
FOR EACH ROW
BEGIN
	if NEW.`Venduto` <> 0 then
		signal sqlstate '45000' set message_text = 'Un nuovo annuncio deve avere inizialmente Venduto = 0';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Annuncio_Update` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Annuncio_Update` BEFORE UPDATE ON `bacheca_elettronica`.`Annuncio`
FOR EACH ROW
BEGIN
	if NEW.`Venduto` not in (0, 1) then
		signal sqlstate '45000' set message_text = 'Valore non valido per l''attributo Venduto';
	end if;
	if OLD.`Venduto` = 1 and NEW.`Venduto` = 0 then
		signal sqlstate '45000' set message_text = 'Un annuncio venduto non può tornare attivo';
	end if;
	if NEW.`Autore` <> OLD.`Autore` then
		signal sqlstate '45000' set message_text = 'Non è consentito modificare l''autore di un annuncio';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Commento_Pubblico` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Commento_Pubblico` BEFORE INSERT ON `bacheca_elettronica`.`Commento_Pubblico`
FOR EACH ROW
BEGIN
	declare var_venduto tinyint default null;
	declare continue handler for not found set var_venduto = null;
	select `Annuncio`.`Venduto` into var_venduto
	from `Annuncio`
	where `Annuncio`.`CodiceAnnuncio` = NEW.`Annuncio`;
	if var_venduto is null then
		signal sqlstate '45000' set message_text = 'Annuncio inesistente';
	end if;
	if var_venduto = 1 then
		signal sqlstate '45000' set message_text = 'Impossibile commentare un annuncio già venduto';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Segue` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Segue` BEFORE INSERT ON `bacheca_elettronica`.`Segue`
FOR EACH ROW
BEGIN
	declare var_venduto tinyint default null;
	declare var_autore varchar(45) default null;
	declare continue handler for not found set var_venduto = null;
	select `Annuncio`.`Venduto`, `Annuncio`.`Autore`
	into var_venduto, var_autore
	from `Annuncio`
	where `Annuncio`.`CodiceAnnuncio` = NEW.`Annuncio`;
	if var_venduto is null then
		signal sqlstate '45000' set message_text = 'Annuncio inesistente';
	end if;
	if var_venduto = 1 then
		signal sqlstate '45000' set message_text = 'Impossibile seguire un annuncio già venduto';
	end if;
	if var_autore = NEW.`Utente` then
		signal sqlstate '45000' set message_text = 'Un utente non può seguire un proprio annuncio';
	end if;
END$$

DROP TRIGGER IF EXISTS `bacheca_elettronica`.`Check_Messaggio_Privato` $$
CREATE TRIGGER `bacheca_elettronica`.`Check_Messaggio_Privato` BEFORE INSERT ON `bacheca_elettronica`.`Messaggio_Privato`
FOR EACH ROW
BEGIN
	declare var_autore varchar(45) default null;
	declare continue handler for not found set var_autore = null;
	if NEW.`Mittente` = NEW.`Destinatario` then
		signal sqlstate '45000' set message_text = 'Il mittente e il destinatario devono essere distinti';
	end if;
	select `Annuncio`.`Autore` into var_autore
	from `Annuncio`
	where `Annuncio`.`CodiceAnnuncio` = NEW.`Annuncio`;
	if var_autore is null then
		signal sqlstate '45000' set message_text = 'Annuncio inesistente';
	end if;
	if (NEW.`Mittente` = var_autore) = (NEW.`Destinatario` = var_autore) then
		signal sqlstate '45000' set message_text = 'Esattamente uno tra mittente e destinatario deve essere l''autore dell''annuncio';
	end if;
END$$

DELIMITER ;

-- -----------------------------------------------------
-- Users and privileges
-- -----------------------------------------------------

DROP USER IF EXISTS login;
CREATE USER 'login' IDENTIFIED BY 'login_password';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`login` TO 'login';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`registra_utente` TO 'login';

DROP USER IF EXISTS utente;
CREATE USER 'utente' IDENTIFIED BY 'utente_password';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`ricerca_annunci_categoria` TO 'utente';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`inserisci_annuncio` TO 'utente';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`invia_messaggio_privato` TO 'utente';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`inserisci_commento_pubblico` TO 'utente';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`contrassegna_venduto` TO 'utente';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`segui_annuncio` TO 'utente';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`leggi_messaggi_utente` TO 'utente';

DROP USER IF EXISTS gestore;
CREATE USER 'gestore' IDENTIFIED BY 'gestore_password';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`report_vendite_utenti` TO 'gestore';
GRANT EXECUTE ON procedure `bacheca_elettronica`.`inserisci_categoria` TO 'gestore';

-- -----------------------------------------------------
-- DEFAULT DATA FOR THE EXAMPLE PROGRAM
-- -----------------------------------------------------

START TRANSACTION;
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('admin.rossi', SHA2('gestore123', 256), 'gestore');
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('admin.bianchi', SHA2('gestore123', 256), 'gestore');
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('m.verdi', SHA2('utente123', 256), 'utente');
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('l.neri', SHA2('utente123', 256), 'utente');
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('g.russo', SHA2('utente123', 256), 'utente');
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('s.ferrari', SHA2('utente123', 256), 'utente');
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('a.esposito', SHA2('utente123', 256), 'utente');
INSERT INTO `bacheca_elettronica`.`Credenziali` (`Username`, `Password`, `Ruolo`) VALUES ('f.romano', SHA2('utente123', 256), 'utente');

INSERT INTO `bacheca_elettronica`.`Utente` (`Username`, `Nome`, `Cognome`, `DataNascita`, `ViaResidenza`, `NumResidenza`, `CittaResidenza`, `CAPResidenza`, `ViaFatturazione`, `NumFatturazione`, `CittaFatturazione`, `CAPFatturazione`) VALUES ('m.verdi', 'Marco', 'Verdi', '1995-04-12', 'Via Roma', '15', 'Roma', '00184', 'Via Milano', '22', 'Roma', '00185');
INSERT INTO `bacheca_elettronica`.`Utente` (`Username`, `Nome`, `Cognome`, `DataNascita`, `ViaResidenza`, `NumResidenza`, `CittaResidenza`, `CAPResidenza`, `ViaFatturazione`, `NumFatturazione`, `CittaFatturazione`, `CAPFatturazione`) VALUES ('l.neri', 'Laura', 'Neri', '1998-09-23', 'Corso Vittorio Emanuele', '104', 'Milano', '20122', NULL, NULL, NULL, NULL);
INSERT INTO `bacheca_elettronica`.`Utente` (`Username`, `Nome`, `Cognome`, `DataNascita`, `ViaResidenza`, `NumResidenza`, `CittaResidenza`, `CAPResidenza`, `ViaFatturazione`, `NumFatturazione`, `CittaFatturazione`, `CAPFatturazione`) VALUES ('g.russo', 'Giuseppe', 'Russo', '1990-01-30', 'Via Toledo', '88', 'Napoli', '80134', 'Via Chiaia', '12', 'Napoli', '80121');
INSERT INTO `bacheca_elettronica`.`Utente` (`Username`, `Nome`, `Cognome`, `DataNascita`, `ViaResidenza`, `NumResidenza`, `CittaResidenza`, `CAPResidenza`, `ViaFatturazione`, `NumFatturazione`, `CittaFatturazione`, `CAPFatturazione`) VALUES ('s.ferrari', 'Sara', 'Ferrari', '2001-07-08', 'Via Indipendenza', '45', 'Bologna', '40121', NULL, NULL, NULL, NULL);
INSERT INTO `bacheca_elettronica`.`Utente` (`Username`, `Nome`, `Cognome`, `DataNascita`, `ViaResidenza`, `NumResidenza`, `CittaResidenza`, `CAPResidenza`, `ViaFatturazione`, `NumFatturazione`, `CittaFatturazione`, `CAPFatturazione`) VALUES ('a.esposito', 'Andrea', 'Esposito', '1987-11-19', 'Via Garibaldi', '31', 'Torino', '10122', 'Corso Francia', '210', 'Torino', '10146');
INSERT INTO `bacheca_elettronica`.`Utente` (`Username`, `Nome`, `Cognome`, `DataNascita`, `ViaResidenza`, `NumResidenza`, `CittaResidenza`, `CAPResidenza`, `ViaFatturazione`, `NumFatturazione`, `CittaFatturazione`, `CAPFatturazione`) VALUES ('f.romano', 'Francesca', 'Romano', '1999-03-05', 'Via Etnea', '170', 'Catania', '95131', NULL, NULL, NULL, NULL);

INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('m.verdi', 'email', 'marco.verdi@email.it', 1);
INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('m.verdi', 'numero di telefono', '+393331112233', 0);
INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('l.neri', 'numero di telefono', '+393402223344', 1);
INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('l.neri', 'email', 'laura.neri@email.it', 0);
INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('g.russo', 'email', 'giuseppe.russo@email.it', 1);
INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('s.ferrari', 'numero di telefono', '3475556677', 1);
INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('a.esposito', 'email', 'andrea.esposito@email.it', 1);
INSERT INTO `bacheca_elettronica`.`Recapito` (`Utente`, `Tipo`, `Valore`, `Preferito`) VALUES ('f.romano', 'email', 'francesca.romano@email.it', 1);

INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Elettronica', NULL);
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Arredamento', NULL);
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Sport e Tempo Libero', NULL);
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Libri e Musica', NULL);
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Motori', NULL);
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Smartphone e Tablet', 'Elettronica');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Computer e Componenti', 'Elettronica');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Console e Videogiochi', 'Elettronica');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Soggiorno e Cucina', 'Arredamento');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Camera da Letto', 'Arredamento');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Ciclismo', 'Sport e Tempo Libero');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Tennis e Padel', 'Sport e Tempo Libero');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Libri Universitari', 'Libri e Musica');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Strumenti Musicali', 'Libri e Musica');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Accessori Auto e Moto', 'Motori');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Accessori Smartphone', 'Smartphone e Tablet');
INSERT INTO `bacheca_elettronica`.`Categoria` (`NomeCategoria`, `CategoriaPadre`) VALUES ('Notebook', 'Computer e Componenti');

INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (1, 'iPhone 14 Pro 256GB nero siderale, completo di scatola e cavo originale, batteria 89%.', 0, 'm.verdi', 'Smartphone e Tablet');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (2, 'MacBook Air M2 13 pollici, 16GB RAM, 512GB SSD, condizioni pari al nuovo.', 0, 'm.verdi', 'Notebook');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (3, 'Cover in pelle originale e caricatore rapido USB-C 30W mai usati.', 0, 'l.neri', 'Accessori Smartphone');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (4, 'Divano 3 posti in tessuto grigio antracite sfoderabile, larghezza 210 cm.', 0, 'g.russo', 'Soggiorno e Cucina');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (5, 'Bici da corsa in carbonio taglia M, cambio Shimano 105, revisionata.', 0, 'a.esposito', 'Ciclismo');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (6, 'Racchetta da padel Babolat Technical Viper con custodia termica inclusa.', 0, 's.ferrari', 'Tennis e Padel');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (7, 'Manuale di Basi di Dati e progettazione relazionale, quinta edizione, senza sottolineature.', 0, 'f.romano', 'Libri Universitari');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (8, 'Chitarra acustica Yamaha F310 con muta di corde di ricambio e plettri.', 0, 'l.neri', 'Strumenti Musicali');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (9, 'PlayStation 5 Standard Edition con due controller DualSense e base di ricarica.', 0, 'g.russo', 'Console e Videogiochi');
INSERT INTO `bacheca_elettronica`.`Annuncio` (`CodiceAnnuncio`, `Descrizione`, `Venduto`, `Autore`, `Categoria`) VALUES (10, 'Set 4 cerchi in lega da 17 pollici compatibili con berline compatte.', 0, 'a.esposito', 'Accessori Auto e Moto');

INSERT INTO `bacheca_elettronica`.`Commento_Pubblico` (`Testo`, `Autore`, `Annuncio`) VALUES ('Ciao, è disponibile anche lo scontrino per la garanzia residua?', 'l.neri', 1);
INSERT INTO `bacheca_elettronica`.`Commento_Pubblico` (`Testo`, `Autore`, `Annuncio`) VALUES ('Sì, fornisco copia della fattura di acquisto originale.', 'm.verdi', 1);
INSERT INTO `bacheca_elettronica`.`Commento_Pubblico` (`Testo`, `Autore`, `Annuncio`) VALUES ('La tastiera ha layout italiano QWERTY?', 's.ferrari', 2);
INSERT INTO `bacheca_elettronica`.`Commento_Pubblico` (`Testo`, `Autore`, `Annuncio`) VALUES ('Confermo, layout italiano ufficiale.', 'm.verdi', 2);
INSERT INTO `bacheca_elettronica`.`Commento_Pubblico` (`Testo`, `Autore`, `Annuncio`) VALUES ('Il divano è smontabile per il trasporto in ascensore?', 'f.romano', 4);

INSERT INTO `bacheca_elettronica`.`Segue` (`Utente`, `Annuncio`) VALUES ('l.neri', 1);
INSERT INTO `bacheca_elettronica`.`Segue` (`Utente`, `Annuncio`) VALUES ('g.russo', 1);
INSERT INTO `bacheca_elettronica`.`Segue` (`Utente`, `Annuncio`) VALUES ('s.ferrari', 2);
INSERT INTO `bacheca_elettronica`.`Segue` (`Utente`, `Annuncio`) VALUES ('f.romano', 4);
INSERT INTO `bacheca_elettronica`.`Segue` (`Utente`, `Annuncio`) VALUES ('m.verdi', 5);

INSERT INTO `bacheca_elettronica`.`Messaggio_Privato` (`Testo`, `Mittente`, `Destinatario`, `Annuncio`) VALUES ('Ciao Marco, sarei interessata all''iPhone. Possiamo incontrarci domani a Roma?', 'l.neri', 'm.verdi', 1);
INSERT INTO `bacheca_elettronica`.`Messaggio_Privato` (`Testo`, `Mittente`, `Destinatario`, `Annuncio`) VALUES ('Ciao Laura, certamente! Domani pomeriggio alle 17:00 va bene.', 'm.verdi', 'l.neri', 1);
INSERT INTO `bacheca_elettronica`.`Messaggio_Privato` (`Testo`, `Mittente`, `Destinatario`, `Annuncio`) VALUES ('Salve, offro 250 euro con ritiro a mio carico questo sabato.', 'f.romano', 'g.russo', 4);
INSERT INTO `bacheca_elettronica`.`Messaggio_Privato` (`Testo`, `Mittente`, `Destinatario`, `Annuncio`) VALUES ('Accetto l''offerta, ti mando l''indirizzo esatto per sabato mattina.', 'g.russo', 'f.romano', 4);
INSERT INTO `bacheca_elettronica`.`Messaggio_Privato` (`Testo`, `Mittente`, `Destinatario`, `Annuncio`) VALUES ('Ciao Andrea, la bici presenta graffi sul telaio?', 'm.verdi', 'a.esposito', 5);
COMMIT;
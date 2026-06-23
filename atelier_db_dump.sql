--
-- PostgreSQL database dump
--

-- Dumped from database version 17.4
-- Dumped by pg_dump version 17.4

-- Started on 2026-06-23 16:59:25

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 220 (class 1259 OID 24730)
-- Name: client; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.client (
    id_client integer NOT NULL,
    last_name character varying(50) NOT NULL,
    first_name character varying(50) NOT NULL,
    middle_name character varying(50),
    phone character varying(20),
    email character varying(100),
    registration_date date DEFAULT CURRENT_DATE NOT NULL,
    height integer,
    chest integer,
    waist integer,
    hips integer
);


ALTER TABLE public.client OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 24729)
-- Name: client_id_client_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.client_id_client_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.client_id_client_seq OWNER TO postgres;

--
-- TOC entry 4935 (class 0 OID 0)
-- Dependencies: 219
-- Name: client_id_client_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.client_id_client_seq OWNED BY public.client.id_client;


--
-- TOC entry 224 (class 1259 OID 24748)
-- Name: image; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.image (
    id_image integer NOT NULL,
    id_model integer,
    file_name character varying(255) NOT NULL,
    type character varying(30) NOT NULL,
    url_path text NOT NULL,
    add_date date DEFAULT CURRENT_DATE NOT NULL
);


ALTER TABLE public.image OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 24747)
-- Name: image_id_image_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.image_id_image_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.image_id_image_seq OWNER TO postgres;

--
-- TOC entry 4936 (class 0 OID 0)
-- Dependencies: 223
-- Name: image_id_image_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.image_id_image_seq OWNED BY public.image.id_image;


--
-- TOC entry 230 (class 1259 OID 24779)
-- Name: inventory_item; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.inventory_item (
    id_inventory_item integer NOT NULL,
    id_model integer NOT NULL,
    inventory_number character varying(20) NOT NULL,
    size character varying(10),
    color character varying(30),
    wear_degree integer,
    status character varying(30) DEFAULT 'На складе'::character varying NOT NULL,
    CONSTRAINT chk_inventory_status CHECK (((status)::text = ANY ((ARRAY['На складе'::character varying, 'В аренде'::character varying, 'Продан'::character varying, 'В производстве'::character varying])::text[]))),
    CONSTRAINT chk_inventory_wear CHECK (((wear_degree >= 1) AND (wear_degree <= 5)))
);


ALTER TABLE public.inventory_item OWNER TO postgres;

--
-- TOC entry 229 (class 1259 OID 24778)
-- Name: inventory_item_id_inventory_item_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.inventory_item_id_inventory_item_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.inventory_item_id_inventory_item_seq OWNER TO postgres;

--
-- TOC entry 4937 (class 0 OID 0)
-- Dependencies: 229
-- Name: inventory_item_id_inventory_item_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.inventory_item_id_inventory_item_seq OWNED BY public.inventory_item.id_inventory_item;


--
-- TOC entry 226 (class 1259 OID 24758)
-- Name: material; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.material (
    id_material integer NOT NULL,
    name character varying(100) NOT NULL,
    category character varying(30) NOT NULL,
    unit character varying(20) NOT NULL,
    quantity numeric(10,2) DEFAULT 0 NOT NULL,
    min_quantity numeric(10,2) DEFAULT 0 NOT NULL,
    price_per_unit numeric(10,2) NOT NULL,
    CONSTRAINT chk_material_min_quantity CHECK ((min_quantity >= (0)::numeric)),
    CONSTRAINT chk_material_price CHECK ((price_per_unit > (0)::numeric)),
    CONSTRAINT chk_material_quantity CHECK ((quantity >= (0)::numeric))
);


ALTER TABLE public.material OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 24757)
-- Name: material_id_material_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.material_id_material_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.material_id_material_seq OWNER TO postgres;

--
-- TOC entry 4938 (class 0 OID 0)
-- Dependencies: 225
-- Name: material_id_material_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.material_id_material_seq OWNED BY public.material.id_material;


--
-- TOC entry 222 (class 1259 OID 24738)
-- Name: model; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.model (
    id_model integer NOT NULL,
    name character varying(100) NOT NULL,
    description text,
    category character varying(30) NOT NULL,
    product_type character varying(50) NOT NULL,
    creation_date date DEFAULT CURRENT_DATE NOT NULL
);


ALTER TABLE public.model OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 24737)
-- Name: model_id_model_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.model_id_model_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.model_id_model_seq OWNER TO postgres;

--
-- TOC entry 4939 (class 0 OID 0)
-- Dependencies: 221
-- Name: model_id_model_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.model_id_model_seq OWNED BY public.model.id_model;


--
-- TOC entry 228 (class 1259 OID 24770)
-- Name: order; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."order" (
    id_order integer NOT NULL,
    id_client integer NOT NULL,
    id_user integer NOT NULL,
    id_model integer,
    order_type character varying(30) NOT NULL,
    status character varying(30) NOT NULL,
    reception_date date NOT NULL,
    completion_date date,
    total_cost numeric(10,2) DEFAULT 0 NOT NULL,
    CONSTRAINT chk_order_total_cost CHECK ((total_cost >= (0)::numeric))
);


ALTER TABLE public."order" OWNER TO postgres;

--
-- TOC entry 227 (class 1259 OID 24769)
-- Name: order_id_order_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.order_id_order_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.order_id_order_seq OWNER TO postgres;

--
-- TOC entry 4940 (class 0 OID 0)
-- Dependencies: 227
-- Name: order_id_order_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.order_id_order_seq OWNED BY public."order".id_order;


--
-- TOC entry 232 (class 1259 OID 24791)
-- Name: order_item; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.order_item (
    id_order_item integer NOT NULL,
    id_order integer NOT NULL,
    id_inventory_item integer,
    client_item_name character varying(100),
    work_type character varying(50) NOT NULL,
    defect_description text,
    item_price numeric(10,2) NOT NULL,
    CONSTRAINT chk_item_price CHECK ((item_price >= (0)::numeric))
);


ALTER TABLE public.order_item OWNER TO postgres;

--
-- TOC entry 231 (class 1259 OID 24790)
-- Name: order_item_id_order_item_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.order_item_id_order_item_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.order_item_id_order_item_seq OWNER TO postgres;

--
-- TOC entry 4941 (class 0 OID 0)
-- Dependencies: 231
-- Name: order_item_id_order_item_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.order_item_id_order_item_seq OWNED BY public.order_item.id_order_item;


--
-- TOC entry 233 (class 1259 OID 24800)
-- Name: order_material; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.order_material (
    id_order integer NOT NULL,
    id_material integer NOT NULL,
    quantity numeric(10,2) NOT NULL,
    CONSTRAINT chk_order_material_qty CHECK ((quantity > (0)::numeric))
);


ALTER TABLE public.order_material OWNER TO postgres;

--
-- TOC entry 237 (class 1259 OID 24817)
-- Name: rental; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.rental (
    id_rental integer NOT NULL,
    id_client integer NOT NULL,
    id_inventory_item integer NOT NULL,
    start_date date NOT NULL,
    planned_return_date date NOT NULL,
    actual_return_date date,
    deposit_amount numeric(10,2) DEFAULT 0 NOT NULL,
    rental_price numeric(10,2) NOT NULL,
    status character varying(20) NOT NULL,
    CONSTRAINT chk_rental_price CHECK ((rental_price > (0)::numeric)),
    CONSTRAINT chk_rental_status CHECK (((status)::text = ANY ((ARRAY['Активна'::character varying, 'Завершена'::character varying, 'Просрочена'::character varying])::text[])))
);


ALTER TABLE public.rental OWNER TO postgres;

--
-- TOC entry 236 (class 1259 OID 24816)
-- Name: rental_id_rental_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.rental_id_rental_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.rental_id_rental_seq OWNER TO postgres;

--
-- TOC entry 4942 (class 0 OID 0)
-- Dependencies: 236
-- Name: rental_id_rental_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.rental_id_rental_seq OWNED BY public.rental.id_rental;


--
-- TOC entry 235 (class 1259 OID 24807)
-- Name: sale; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.sale (
    id_sale integer NOT NULL,
    id_client integer NOT NULL,
    id_inventory_item integer NOT NULL,
    sale_date date NOT NULL,
    amount numeric(10,2) NOT NULL,
    payment_type character varying(20) NOT NULL,
    CONSTRAINT chk_sale_amount CHECK ((amount > (0)::numeric))
);


ALTER TABLE public.sale OWNER TO postgres;

--
-- TOC entry 234 (class 1259 OID 24806)
-- Name: sale_id_sale_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.sale_id_sale_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.sale_id_sale_seq OWNER TO postgres;

--
-- TOC entry 4943 (class 0 OID 0)
-- Dependencies: 234
-- Name: sale_id_sale_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.sale_id_sale_seq OWNED BY public.sale.id_sale;


--
-- TOC entry 218 (class 1259 OID 24717)
-- Name: user; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."user" (
    id_user integer NOT NULL,
    login character varying(50) NOT NULL,
    password character varying(255) NOT NULL,
    role character varying(30) NOT NULL,
    last_name character varying(50) NOT NULL,
    first_name character varying(50) NOT NULL,
    middle_name character varying(50),
    failed_attempts integer DEFAULT 0 NOT NULL,
    is_blocked boolean DEFAULT false NOT NULL,
    last_active_date timestamp without time zone,
    must_change_password boolean DEFAULT true NOT NULL,
    CONSTRAINT chk_failed_attempts CHECK ((failed_attempts >= 0))
);


ALTER TABLE public."user" OWNER TO postgres;

--
-- TOC entry 217 (class 1259 OID 24716)
-- Name: user_id_user_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.user_id_user_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.user_id_user_seq OWNER TO postgres;

--
-- TOC entry 4944 (class 0 OID 0)
-- Dependencies: 217
-- Name: user_id_user_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.user_id_user_seq OWNED BY public."user".id_user;


--
-- TOC entry 4694 (class 2604 OID 24733)
-- Name: client id_client; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.client ALTER COLUMN id_client SET DEFAULT nextval('public.client_id_client_seq'::regclass);


--
-- TOC entry 4698 (class 2604 OID 24751)
-- Name: image id_image; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.image ALTER COLUMN id_image SET DEFAULT nextval('public.image_id_image_seq'::regclass);


--
-- TOC entry 4705 (class 2604 OID 24782)
-- Name: inventory_item id_inventory_item; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.inventory_item ALTER COLUMN id_inventory_item SET DEFAULT nextval('public.inventory_item_id_inventory_item_seq'::regclass);


--
-- TOC entry 4700 (class 2604 OID 24761)
-- Name: material id_material; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.material ALTER COLUMN id_material SET DEFAULT nextval('public.material_id_material_seq'::regclass);


--
-- TOC entry 4696 (class 2604 OID 24741)
-- Name: model id_model; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.model ALTER COLUMN id_model SET DEFAULT nextval('public.model_id_model_seq'::regclass);


--
-- TOC entry 4703 (class 2604 OID 24773)
-- Name: order id_order; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."order" ALTER COLUMN id_order SET DEFAULT nextval('public.order_id_order_seq'::regclass);


--
-- TOC entry 4707 (class 2604 OID 24794)
-- Name: order_item id_order_item; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_item ALTER COLUMN id_order_item SET DEFAULT nextval('public.order_item_id_order_item_seq'::regclass);


--
-- TOC entry 4709 (class 2604 OID 24820)
-- Name: rental id_rental; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rental ALTER COLUMN id_rental SET DEFAULT nextval('public.rental_id_rental_seq'::regclass);


--
-- TOC entry 4708 (class 2604 OID 24810)
-- Name: sale id_sale; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sale ALTER COLUMN id_sale SET DEFAULT nextval('public.sale_id_sale_seq'::regclass);


--
-- TOC entry 4690 (class 2604 OID 24720)
-- Name: user id_user; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."user" ALTER COLUMN id_user SET DEFAULT nextval('public.user_id_user_seq'::regclass);


--
-- TOC entry 4912 (class 0 OID 24730)
-- Dependencies: 220
-- Data for Name: client; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.client (id_client, last_name, first_name, middle_name, phone, email, registration_date, height, chest, waist, hips) FROM stdin;
1	Иванова	Анна	Сергеевна	+79161234567	anna@mail.ru	2026-06-11	165	88	68	94
2	Петров	Иван	Алексеевич	+79031234568	petrov@mail.ru	2026-06-11	180	100	82	105
3	Смирнова	Ольга	Дмитриевна	+79261234569	olga@mail.ru	2026-06-11	170	85	65	90
4	Козлов	Денис	Викторович	+79111234570	denis@mail.ru	2026-06-11	175	92	74	98
5	Федорова	Елена	Игоревна	+79181234571	elena@mail.ru	2026-06-11	168	80	62	88
6	Морозов	Алексей	Павлович	+79051234572	alex@mail.ru	2026-06-11	185	105	88	112
7	Волкова	Мария	Андреевна	+79261234573	maria@mail.ru	2026-06-11	172	82	64	91
8	Степанов	Николай	Сергеевич	+79111234574	nikolay@mail.ru	2026-06-11	178	96	78	102
9	Зайцева	Анастасия	Ильинична	+79031234575	anastasia@mail.ru	2026-06-11	160	78	60	85
10	Григорьев	Павел	Дмитриевич	+79261234576	pavel@mail.ru	2026-06-11	182	102	84	110
\.


--
-- TOC entry 4916 (class 0 OID 24748)
-- Dependencies: 224
-- Data for Name: image; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.image (id_image, id_model, file_name, type, url_path, add_date) FROM stdin;
1	1	dress_spring_concept.png	Концепт	/images/concepts/dress_spring_concept.png	2026-06-11
2	1	dress_spring_photo.jpg	Фото_модели	/images/real/dress_spring_photo.jpg	2026-06-11
3	2	sweater_oversize_ai.png	Концепт	/images/concepts/sweater_oversize_ai.png	2026-06-11
4	3	suit_classic_photo.jpg	Фото_модели	/images/real/suit_classic_photo.jpg	2026-06-11
5	4	scarf_snood_ai.png	Концепт	/images/concepts/scarf_snood_ai.png	2026-06-11
\.


--
-- TOC entry 4922 (class 0 OID 24779)
-- Dependencies: 230
-- Data for Name: inventory_item; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.inventory_item (id_inventory_item, id_model, inventory_number, size, color, wear_degree, status) FROM stdin;
1	1	INV-001	42	Белый	\N	На складе
2	1	INV-002	44	Белый	\N	В аренде
3	2	INV-003	One size	Серый	2	На складе
4	3	INV-004	48	Черный	\N	Продан
5	4	INV-005	One size	Красный	\N	На складе
6	5	INV-006	44	Синий	\N	В производстве
\.


--
-- TOC entry 4918 (class 0 OID 24758)
-- Dependencies: 226
-- Data for Name: material; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.material (id_material, name, category, unit, quantity, min_quantity, price_per_unit) FROM stdin;
1	Хлопок белый	Ткань	м	50.00	10.00	350.00
2	Шерсть мериноса	Пряжа	м	20.00	5.00	500.00
3	Нитки полиэстер	Фурнитура	шт	100.00	20.00	45.00
4	Молния 20 см	Фурнитура	шт	30.00	5.00	60.00
5	Пуговицы деревянные	Фурнитура	шт	50.00	10.00	25.00
6	Кружево гипюр	Ткань	м	15.00	3.00	800.00
\.


--
-- TOC entry 4914 (class 0 OID 24738)
-- Dependencies: 222
-- Data for Name: model; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.model (id_model, name, description, category, product_type, creation_date) FROM stdin;
1	Платье "Весна"	\N	Шитье	Платье	2026-06-11
2	Свитер оверсайз	\N	Вязка	Свитер	2026-06-11
3	Костюм классический	\N	Шитье	Костюм	2026-06-11
4	Шарф снуд	\N	Вязка	Шарф	2026-06-11
5	Юбка-карандаш	\N	Шитье	Юбка	2026-06-11
\.


--
-- TOC entry 4920 (class 0 OID 24770)
-- Dependencies: 228
-- Data for Name: order; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."order" (id_order, id_client, id_user, id_model, order_type, status, reception_date, completion_date, total_cost) FROM stdin;
6	1	2	1	Пошив	Принят	2024-12-01	\N	3500.00
7	2	3	2	Пошив	В работе	2024-12-05	\N	2000.00
8	3	2	\N	Ремонт	Принят	2024-12-10	\N	800.00
9	4	1	3	Пошив	Готов	2024-11-15	2024-12-01	12000.00
10	5	3	4	Пошив	Принят	2024-12-12	\N	1500.00
\.


--
-- TOC entry 4924 (class 0 OID 24791)
-- Dependencies: 232
-- Data for Name: order_item; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.order_item (id_order_item, id_order, id_inventory_item, client_item_name, work_type, defect_description, item_price) FROM stdin;
7	6	\N	Платье "Весна"	Пошив	Пошить платье по модели	3500.00
8	7	\N	Свитер	Пошив	Связать свитер оверсайз	2000.00
9	8	\N	Куртка клиента	Замена молнии	Заменить молнию на куртке	800.00
10	9	4	\N	Пошив	Пошить костюм классический	12000.00
11	10	\N	Шарф	Пошив	Связать шарф-снуд	1500.00
12	7	\N	Подкладка свитера	Укрепление	Укрепить подкладку свитера	500.00
\.


--
-- TOC entry 4925 (class 0 OID 24800)
-- Dependencies: 233
-- Data for Name: order_material; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.order_material (id_order, id_material, quantity) FROM stdin;
6	1	3.00
7	2	2.50
9	1	4.00
9	4	2.00
10	2	1.00
8	3	0.50
\.


--
-- TOC entry 4929 (class 0 OID 24817)
-- Dependencies: 237
-- Data for Name: rental; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.rental (id_rental, id_client, id_inventory_item, start_date, planned_return_date, actual_return_date, deposit_amount, rental_price, status) FROM stdin;
1	3	2	2024-12-01	2024-12-10	\N	2000.00	1500.00	Активна
2	5	5	2024-12-05	2024-12-15	2024-12-14	1000.00	800.00	Завершена
3	4	3	2024-11-20	2024-11-30	\N	1500.00	1200.00	Просрочена
4	1	1	2025-01-10	2025-01-20	\N	2500.00	2000.00	Активна
5	2	6	2025-01-15	2025-01-25	\N	1800.00	1500.00	Активна
\.


--
-- TOC entry 4927 (class 0 OID 24807)
-- Dependencies: 235
-- Data for Name: sale; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.sale (id_sale, id_client, id_inventory_item, sale_date, amount, payment_type) FROM stdin;
1	4	4	2024-12-01	15000.00	Карта
2	1	1	2024-12-05	4000.00	Наличные
3	2	2	2024-12-10	2500.00	СБП
4	5	3	2024-12-15	1800.00	Наличные
5	3	5	2024-12-20	1200.00	Карта
\.


--
-- TOC entry 4910 (class 0 OID 24717)
-- Dependencies: 218
-- Data for Name: user; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."user" (id_user, login, password, role, last_name, first_name, middle_name, failed_attempts, is_blocked, last_active_date, must_change_password) FROM stdin;
4	photo1	photo123	Фотограф	Козлов	Дмитрий	Алексеевич	0	f	2026-06-20 19:37:48.782044	f
3	vyazal1	1	Вязальщица	Сидорова	Елена	Петровна	0	f	2026-06-22 22:00:47.728	f
13	1	default123	Швея	Нов	Пользователь	\N	0	f	2026-06-22 19:24:00.008	f
2	shveya1	1234	Швея	Иванова	Мария	Ивановна	0	f	2026-06-22 18:56:58.182	f
15	3	1	Фотограф	Новыйd	Пользовательs	3	3	t	2026-06-22 19:33:14.457	f
5	ai1	ai123	Нейро-инженер	Смирнов	Игорь	Викторович	0	f	2026-06-22 18:57:00.032	f
17	5	321	Фотограф	Н	П	a	0	f	2026-06-22 22:02:41.577	f
11	New	default123	Швея	Новый	Пользователь	\N	0	f	2026-06-23 13:31:40.23	t
1	admin	admin123	Администратор	Петрова	Анна	Сергеевна	0	f	2026-06-23 14:50:27.309	f
12	Test	default123	Нейро-инженер	test	test	t	0	f	2026-06-22 19:11:46.325	f
16	4	12	Швея	Новыйg	Пользовательg	\N	0	f	2026-06-22 21:36:48.043	f
\.


--
-- TOC entry 4945 (class 0 OID 0)
-- Dependencies: 219
-- Name: client_id_client_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.client_id_client_seq', 10, true);


--
-- TOC entry 4946 (class 0 OID 0)
-- Dependencies: 223
-- Name: image_id_image_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.image_id_image_seq', 5, true);


--
-- TOC entry 4947 (class 0 OID 0)
-- Dependencies: 229
-- Name: inventory_item_id_inventory_item_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.inventory_item_id_inventory_item_seq', 6, true);


--
-- TOC entry 4948 (class 0 OID 0)
-- Dependencies: 225
-- Name: material_id_material_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.material_id_material_seq', 6, true);


--
-- TOC entry 4949 (class 0 OID 0)
-- Dependencies: 221
-- Name: model_id_model_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.model_id_model_seq', 5, true);


--
-- TOC entry 4950 (class 0 OID 0)
-- Dependencies: 227
-- Name: order_id_order_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.order_id_order_seq', 10, true);


--
-- TOC entry 4951 (class 0 OID 0)
-- Dependencies: 231
-- Name: order_item_id_order_item_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.order_item_id_order_item_seq', 12, true);


--
-- TOC entry 4952 (class 0 OID 0)
-- Dependencies: 236
-- Name: rental_id_rental_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.rental_id_rental_seq', 5, true);


--
-- TOC entry 4953 (class 0 OID 0)
-- Dependencies: 234
-- Name: sale_id_sale_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.sale_id_sale_seq', 5, true);


--
-- TOC entry 4954 (class 0 OID 0)
-- Dependencies: 217
-- Name: user_id_user_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.user_id_user_seq', 17, true);


--
-- TOC entry 4728 (class 2606 OID 24736)
-- Name: client client_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.client
    ADD CONSTRAINT client_pkey PRIMARY KEY (id_client);


--
-- TOC entry 4732 (class 2606 OID 24756)
-- Name: image image_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.image
    ADD CONSTRAINT image_pkey PRIMARY KEY (id_image);


--
-- TOC entry 4738 (class 2606 OID 24789)
-- Name: inventory_item inventory_item_inventory_number_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.inventory_item
    ADD CONSTRAINT inventory_item_inventory_number_key UNIQUE (inventory_number);


--
-- TOC entry 4740 (class 2606 OID 24787)
-- Name: inventory_item inventory_item_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.inventory_item
    ADD CONSTRAINT inventory_item_pkey PRIMARY KEY (id_inventory_item);


--
-- TOC entry 4734 (class 2606 OID 24768)
-- Name: material material_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.material
    ADD CONSTRAINT material_pkey PRIMARY KEY (id_material);


--
-- TOC entry 4730 (class 2606 OID 24746)
-- Name: model model_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.model
    ADD CONSTRAINT model_pkey PRIMARY KEY (id_model);


--
-- TOC entry 4742 (class 2606 OID 24799)
-- Name: order_item order_item_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_item
    ADD CONSTRAINT order_item_pkey PRIMARY KEY (id_order_item);


--
-- TOC entry 4744 (class 2606 OID 24805)
-- Name: order_material order_material_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_material
    ADD CONSTRAINT order_material_pkey PRIMARY KEY (id_order, id_material);


--
-- TOC entry 4736 (class 2606 OID 24777)
-- Name: order order_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."order"
    ADD CONSTRAINT order_pkey PRIMARY KEY (id_order);


--
-- TOC entry 4750 (class 2606 OID 24825)
-- Name: rental rental_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rental
    ADD CONSTRAINT rental_pkey PRIMARY KEY (id_rental);


--
-- TOC entry 4746 (class 2606 OID 24815)
-- Name: sale sale_id_inventory_item_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sale
    ADD CONSTRAINT sale_id_inventory_item_key UNIQUE (id_inventory_item);


--
-- TOC entry 4748 (class 2606 OID 24813)
-- Name: sale sale_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sale
    ADD CONSTRAINT sale_pkey PRIMARY KEY (id_sale);


--
-- TOC entry 4724 (class 2606 OID 24728)
-- Name: user user_login_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."user"
    ADD CONSTRAINT user_login_key UNIQUE (login);


--
-- TOC entry 4726 (class 2606 OID 24726)
-- Name: user user_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."user"
    ADD CONSTRAINT user_pkey PRIMARY KEY (id_user);


--
-- TOC entry 4751 (class 2606 OID 24826)
-- Name: image fk_image_model; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.image
    ADD CONSTRAINT fk_image_model FOREIGN KEY (id_model) REFERENCES public.model(id_model) ON DELETE SET NULL;


--
-- TOC entry 4755 (class 2606 OID 24846)
-- Name: inventory_item fk_inventory_model; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.inventory_item
    ADD CONSTRAINT fk_inventory_model FOREIGN KEY (id_model) REFERENCES public.model(id_model) ON DELETE RESTRICT;


--
-- TOC entry 4758 (class 2606 OID 24866)
-- Name: order_material fk_ord_mat_material; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_material
    ADD CONSTRAINT fk_ord_mat_material FOREIGN KEY (id_material) REFERENCES public.material(id_material) ON DELETE RESTRICT;


--
-- TOC entry 4759 (class 2606 OID 24861)
-- Name: order_material fk_ord_mat_order; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_material
    ADD CONSTRAINT fk_ord_mat_order FOREIGN KEY (id_order) REFERENCES public."order"(id_order) ON DELETE CASCADE;


--
-- TOC entry 4752 (class 2606 OID 24831)
-- Name: order fk_order_client; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."order"
    ADD CONSTRAINT fk_order_client FOREIGN KEY (id_client) REFERENCES public.client(id_client) ON DELETE RESTRICT;


--
-- TOC entry 4756 (class 2606 OID 24856)
-- Name: order_item fk_order_item_inventory; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_item
    ADD CONSTRAINT fk_order_item_inventory FOREIGN KEY (id_inventory_item) REFERENCES public.inventory_item(id_inventory_item) ON DELETE SET NULL;


--
-- TOC entry 4757 (class 2606 OID 24851)
-- Name: order_item fk_order_item_order; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_item
    ADD CONSTRAINT fk_order_item_order FOREIGN KEY (id_order) REFERENCES public."order"(id_order) ON DELETE CASCADE;


--
-- TOC entry 4753 (class 2606 OID 24841)
-- Name: order fk_order_model; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."order"
    ADD CONSTRAINT fk_order_model FOREIGN KEY (id_model) REFERENCES public.model(id_model) ON DELETE SET NULL;


--
-- TOC entry 4754 (class 2606 OID 24836)
-- Name: order fk_order_user; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."order"
    ADD CONSTRAINT fk_order_user FOREIGN KEY (id_user) REFERENCES public."user"(id_user) ON DELETE RESTRICT;


--
-- TOC entry 4762 (class 2606 OID 24881)
-- Name: rental fk_rental_client; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rental
    ADD CONSTRAINT fk_rental_client FOREIGN KEY (id_client) REFERENCES public.client(id_client) ON DELETE RESTRICT;


--
-- TOC entry 4763 (class 2606 OID 24886)
-- Name: rental fk_rental_inventory; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rental
    ADD CONSTRAINT fk_rental_inventory FOREIGN KEY (id_inventory_item) REFERENCES public.inventory_item(id_inventory_item) ON DELETE RESTRICT;


--
-- TOC entry 4760 (class 2606 OID 24871)
-- Name: sale fk_sale_client; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sale
    ADD CONSTRAINT fk_sale_client FOREIGN KEY (id_client) REFERENCES public.client(id_client) ON DELETE RESTRICT;


--
-- TOC entry 4761 (class 2606 OID 24876)
-- Name: sale fk_sale_inventory; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sale
    ADD CONSTRAINT fk_sale_inventory FOREIGN KEY (id_inventory_item) REFERENCES public.inventory_item(id_inventory_item) ON DELETE RESTRICT;


-- Completed on 2026-06-23 16:59:25

--
-- PostgreSQL database dump complete
--


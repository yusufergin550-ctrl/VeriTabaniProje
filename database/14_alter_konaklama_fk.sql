USE otel_rezervasyon;

ALTER TABLE konaklamalar
ADD CONSTRAINT fk_konaklama_personel
FOREIGN KEY (personel_id) REFERENCES personel(id);

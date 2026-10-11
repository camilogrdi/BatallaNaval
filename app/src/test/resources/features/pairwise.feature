Feature: test para el modelo del juego utilizando el criterio Pairwise coverage


    

    Examples:
    | tiene_pendientes | posiciones_en_tablero | ocupada_enemigo | ocupada_amigo | fase     | orientacion | sector           | 
    | True	           | True	               | True	         | True          | SETUP    | Horizontal  | Arriba izquierda |
    | False	           | False	               | False	         | False	     | PLAYING	| Vertical    |	Arriba izquierda |
    | False	           | False	               | True	         | True	         | FINISHED	| Horizontal  |	Arriba derecha   |
    | True	           | True	               | False	         | False	     | FINISHED	| Vertical	  | Centro           | 
    | False	           | True	               | False	         | False	     | SETUP	| Horizontal  | Abajo izquierda  |
    | True	           | False	               | True	         | True	         | PLAYING	| Vertical    |	Abajo izquierda  |
    | True	           | True	               | False	         | True	         | PLAYING	| Horizontal  | Abajo derecha    |
    | False	           | False	               | True	         | False	     | SETUP	| Vertical	  | Abajo derecha    |
    | True	           | True	               | False	         | False	     | SETUP    | Vertical	  | Arriba derecha   |
    | False	           | False	               | True	         | True	         | SETUP    | Horizontal  | Centro           |
    | True	           | True	               | True	         | True	         | FINISHED	| Horizontal  | Arriba izquierda |
    | True	           | True	               | True	         | True	         | PLAYING	| Horizontal  | Arriba derecha   |
    | True	           | True	               | True	         | True	         | PLAYING	| Horizontal  | Centro           |
    | True	           | True	               | True	         | True	         | FINISHED	| Horizontal  | Abajo izquierda  |
    | True	           | True	               | True	         | True	         | FINISHED	| Horizontal  | Abajo derecha    |
import { useRef } from 'react'
import { addComment } from '../services/api';
import { useNavigate } from 'react-router-dom';

const Comentarios = () => {
  const navigator = useNavigate();

  const inputNome = useRef();
  const inputComentario = useRef();

  const handleSubmit = (e) => {
    e.preventDefault();

    const user = {
      nome: inputNome.current.value,
      comentario: inputComentario.current.value, // ✅ corrigido
    };

    addComment(user)
      .then((response) => {
        localStorage.setItem(
          "usuarioLogado",
          JSON.stringify(response.data)
        );
        navigator("/home");
      })
      .catch((error) => console.error(error));
  };

  return (
    <form onSubmit={handleSubmit}>
      <input type="text" placeholder="nome" ref={inputNome} />
      <br /><br />

      <input type="text" placeholder="comentario" ref={inputComentario} />
      <br /><br />

      <button className="submit" type="submit">
        Enviar
      </button>
    </form>
  );
};

export default Comentarios;

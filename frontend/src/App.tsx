import { useEffect, useState } from 'react'
import axios from 'axios'
import { Client } from '@stomp/stompjs'
import './index.css'

interface Post {
  id: string;
  titulo: string;
  conteudo: string;
  autor: string;
  comunidade: string;
  curtidas: number;
}

function App() {
  const [posts, setPosts] = useState<Post[]>([])
  const [titulo, setTitulo] = useState('')
  const [conteudo, setConteudo] = useState('')

  useEffect(() => {
    // Configurar WebSocket com STOMP
    const client = new Client({
      brokerURL: import.meta.env.VITE_WS_URL || 'ws://localhost:8080/ws-y2k/websocket',
      reconnectDelay: 5000,
      onConnect: () => {
        console.log('Conectado ao WebSocket! Y2K Vibes no ar!');
        // Inscrever no tópico
        client.subscribe('/topic/posts', (message) => {
          const novoPost = JSON.parse(message.body);
          setPosts((prevPosts) => [novoPost, ...prevPosts]);
        });
      },
    });

    client.activate();

    return () => {
      client.deactivate();
    };
  }, []);

  const publicarPost = async () => {
    if (!titulo || !conteudo) return;
    try {
      await axios.post(import.meta.env.VITE_API_URL || 'http://localhost:8080/api/posts', {
        titulo,
        conteudo,
        autor: 'Usuário Y2K',
        comunidade: 'Y2K Nostalgia Club'
      });
      setTitulo('');
      setConteudo('');
    } catch (e) {
      console.error('Erro ao publicar:', e);
    }
  };

  return (
    <div className="app-container">
      <header style={{ marginBottom: '2rem' }}>
        <h1>[Y2K Social] Feed</h1>
        <p>Bem-vindo à plataforma de comunidades temática Frutiger Aero.</p>
      </header>

      <section className="card">
        <h2>Criar Post</h2>
        <input 
          type="text" 
          placeholder="Título Nostálgico"
          value={titulo}
          onChange={(e) => setTitulo(e.target.value)}
        />
        <textarea 
          placeholder="Lembram do MSN Messenger?" 
          rows={3}
          value={conteudo}
          onChange={(e) => setConteudo(e.target.value)}
        />
        <button onClick={publicarPost} className="button-primary">Tocar Buzina e Publicar</button>
      </section>

      <section>
        <h2>Feed em Tempo Real</h2>
        {posts.length === 0 ? (
          <p>Nenhum post recebido ainda. Seja o primeiro a postar!</p>
        ) : (
          posts.map(post => (
            <div key={post.id} className="card post-item">
              <span className="post-author">{post.autor}</span>
              <span className="post-community">{post.comunidade}</span>
              <h3>{post.titulo}</h3>
              <p>{post.conteudo}</p>
              <div style={{ marginTop: '10px' }}>
                <span style={{ fontSize: '0.9em', color: 'var(--text-sec)' }}>
                  ❤ {post.curtidas} curtidas
                </span>
              </div>
            </div>
          ))
        )}
      </section>
    </div>
  )
}

export default App


import React, {useEffect, useState} from 'react';

const API_BASE = import.meta.env.VITE_API_BASE || 'http://localhost:8080/api';

const styles = {
  container: { maxWidth: 900, margin: '0 auto', fontFamily: 'Inter, Arial, sans-serif' },
  card: { boxShadow: '0 2px 8px rgba(0,0,0,0.08)', padding: 16, borderRadius: 8, marginBottom: 16 },
  formRow: { display: 'flex', gap: 8, marginBottom: 8 },
  input: { flex: 1, padding: 8, borderRadius: 6, border: '1px solid #ddd' },
  button: { padding: '8px 12px', borderRadius: 6, border: 'none', cursor: 'pointer' },
  table: { width: '100%', borderCollapse: 'collapse' },
  th: { textAlign: 'left', padding: 8, borderBottom: '1px solid #eee' },
  td: { padding: 8, borderBottom: '1px solid #f6f6f6' }
};

export default function Clients(){
  const [clients, setClients] = useState([]);
  const [form, setForm] = useState({ name: '', email: '', birthDate: '', document: ''});
  const [editingId, setEditingId] = useState(null);
  useEffect(()=>{ fetchClients(); }, []);

  function validateForm(){
    const errors = [];
    if(!form.name || form.name.trim().length < 2) errors.push('Nome deve ter ao menos 2 caracteres');
    const emailRe = /^[^@\s]+@[^@\s]+\.[^@\s]+$/;
    if(!form.email || !emailRe.test(form.email)) errors.push('Email inválido');
    if(!form.birthDate) errors.push('Data de nascimento é obrigatória');
    else {
      const d = new Date(form.birthDate);
      const now = new Date();
      if(isNaN(d.getTime())) errors.push('Data de nascimento inválida');
      if(d > now) errors.push('Data de nascimento não pode ser no futuro');
    }
    if(!form.document || form.document.trim().length < 5) errors.push('Documento inválido');
    return errors;
  }

  async function fetchClients(){
    try {
      const res = await fetch(`${API_BASE}/clients`);
      const data = await res.json();
      setClients(data);
    } catch(e){ console.error(e); }
  }

  async function submit(e){
    e.preventDefault();
    const errors = validateForm();
    if(errors.length){ alert(errors.join('\n')); return; }
    try {
      const method = editingId ? 'PUT' : 'POST';
      const url = editingId ? `${API_BASE}/clients/${editingId}` : `${API_BASE}/clients`;
      const res = await fetch(url, {
        method,
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(form)
      });
      if (!res.ok) {
        let errTxt = 'Erro ao salvar';
        try {
          const json = await res.json();
          if(json.errors) errTxt = json.errors.join('\n');
          else if(json.error) errTxt = json.error;
          else if(json.message) errTxt = json.message;
        } catch(e){
          const txt = await res.text().catch(()=>null);
          if(txt) errTxt = txt;
        }
        throw new Error(errTxt);
      }
      setForm({ name: '', email: '', birthDate: '', document: ''});
      setEditingId(null);
      fetchClients();
    } catch(err){
      console.error("Falha ao salvar:", err);
      alert("Falha ao salvar: " + (err.message || err));
    }
  }

  function editClient(c){
    setEditingId(c.id);
    setForm({ name: c.name, email: c.email, birthDate: c.birthDate, document: c.document });
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  async function deleteClient(id){
    if(!confirm('Remover cliente?')) return;
    try{
      const res = await fetch(`${API_BASE}/clients/${id}`, { method: 'DELETE' });
      if(!res.ok) throw new Error('Erro ao remover');
      fetchClients();
    }catch(e){ console.error(e); alert('Erro ao remover'); }
  }

  return (
    <div style={styles.container}>
      <div style={styles.card}>
        <h2>{editingId ? 'Editar cliente' : 'Novo cliente'}</h2>
        <form onSubmit={submit}>
          <div style={styles.formRow}>
            <input style={styles.input} placeholder="Nome" value={form.name} onChange={e => setForm({...form, name: e.target.value})} required />
            <input style={styles.input} placeholder="Email" type="email" value={form.email} onChange={e => setForm({...form, email: e.target.value})} required />
          </div>
          <div style={styles.formRow}>
            <input style={styles.input} placeholder="BirthDate (YYYY-MM-DD)" value={form.birthDate} onChange={e => setForm({...form, birthDate: e.target.value})} required />
            <input style={styles.input} placeholder="Documento" value={form.document} onChange={e => setForm({...form, document: e.target.value})} required />
          </div>
          <div style={{ display: 'flex', gap: 8 }}>
            <button style={{...styles.button, background: '#2563eb', color: '#fff'}} type="submit">{editingId ? 'Salvar' : 'Criar'}</button>
            {editingId && <button type="button" onClick={()=>{ setEditingId(null); setForm({ name: '', email: '', birthDate: '', document: ''}) }} style={{...styles.button}}>Cancelar</button>}
          </div>
        </form>
      </div>

      <div style={styles.card}>
        <h2>Clientes</h2>
        <table style={styles.table}>
          <thead>
            <tr>
              <th style={styles.th}>Nome</th>
              <th style={styles.th}>Email</th>
              <th style={styles.th}>Nascimento</th>
              <th style={styles.th}>Documento</th>
              <th style={styles.th}>Ações</th>
            </tr>
          </thead>
          <tbody>
            {clients.map(c => (
              <tr key={c.id}>
                <td style={styles.td}>{c.name}</td>
                <td style={styles.td}>{c.email}</td>
                <td style={styles.td}>{c.birthDate}</td>
                <td style={styles.td}>{c.document}</td>
                <td style={styles.td}>
                  <button onClick={()=>editClient(c)} style={{...styles.button, marginRight:8}}>Editar</button>
                  <button onClick={()=>deleteClient(c.id)} style={{...styles.button}}>Remover</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
